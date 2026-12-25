package com.interview.year2026.oopsdesign;

public class EmailService {

    public void sendEmail(){
        connect();
        authenticate();
        log();
        disconnect();
        System.out.println("Send Emal");
    }
    private void connect(){
        System.out.println("connect..  ");
    }
    public void authenticate(){
        System.out.println("Authenticate...");
    }
    private void log(){
        System.out.println("Logging...");
    }
    private void disconnect(){
        System.out.println("disconnect");
    }

}
