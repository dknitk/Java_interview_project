package com.batch;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class App {

    private static String API_KEY;
    private static final String BASE_URL = "https://mobile.fmcsa.dot.gov/qc/services/";
    private static final String API_ONE_URL = "carriers/%s?webKey=%s";
    private static final String API_TWO_URL = "carriers/%s/cargo-carried?webKey=%s";
    private static final String SOURCE_DATA_FILE_PATH = "dot_numbers.csv";
    private static final String API_ONE_OUTPUT_FILE_PATH = "api_one_response.csv";
    private static final String API_TWO_OUTPUT_FILE_PATH = "api_two_response.csv";
    private static final String FAILURE_OUTPUT_FILE_PATH = "api_failure_response.csv";
    private static final String HTTP_SUCCESS_CODE = "200";
    private static final int PROCESS_ITERATION = 30;

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java App <API_KEY>");
            System.exit(1);
        }

        API_KEY = args[0];

        ArrayList<String> dots = readSourceData();

        try (BufferedWriter responseOneWriter = new BufferedWriter(new FileWriter(API_ONE_OUTPUT_FILE_PATH));
             BufferedWriter responseTwoWriter = new BufferedWriter(new FileWriter(API_TWO_OUTPUT_FILE_PATH));
             BufferedWriter responseFailureWriter = new BufferedWriter(new FileWriter(FAILURE_OUTPUT_FILE_PATH))) {

            int counter = 0;
            for (String dot : dots) {
                ApiResponse apiResponseOne = makeNetworkCall(generateApiUrl(API_ONE_URL, dot));
                ApiResponse apiResponseTwo = makeNetworkCall(generateApiUrl(API_TWO_URL, dot));

                if (!HTTP_SUCCESS_CODE.equals(apiResponseOne.getResponseCode()) || !HTTP_SUCCESS_CODE.equals(apiResponseTwo.getResponseCode())) {
                    responseFailureWriter.write(dot);
                    responseFailureWriter.newLine();
                } else {
                    writeResponse(responseOneWriter, dot, apiResponseOne.getResponseBody());
                    writeResponse(responseTwoWriter, dot, apiResponseTwo.getResponseBody());
                }

                if (++counter % PROCESS_ITERATION == 0) {
                    flushWriters(responseOneWriter, responseTwoWriter, responseFailureWriter);
                }
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            System.out.println("PROCESS COMPLETE");
        }
    }

    private static ArrayList<String> readSourceData() {
        ArrayList<String> dots = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SOURCE_DATA_FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                dots.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading source file: " + e.getMessage());
        }
        return dots;
    }

    private static ApiResponse makeNetworkCall(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            StringBuilder response = new StringBuilder();
            try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }

            return new ApiResponse(String.valueOf(connection.getResponseCode()), response.toString());
        } catch (IOException e) {
            System.err.println("Error making network call: " + e.getMessage());
            return new ApiResponse("000", "ERROR");
        }
    }

    private static String generateApiUrl(String apiUrl, String dot) {
        return BASE_URL + String.format(apiUrl, dot, API_KEY);
    }

    private static void writeResponse(BufferedWriter writer, String dot, String responseBody) throws IOException {
        writer.write(dot + "\t" + responseBody);
        writer.newLine();
    }

    private static void flushWriters(BufferedWriter... writers) throws IOException {
        for (BufferedWriter writer : writers) {
            writer.flush();
        }
    }
}
