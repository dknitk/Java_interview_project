package com.interview.year2026.generic;

import java.util.ArrayList;

public class GenericMain {

    public static void main(String[] args) {
        System.out.println("Generic Example....");

        ArrayList<String> list = new ArrayList();
        list.add("Hello");
/*        list.add(123);
        list.add(3.24);*/

       /* System.out.println(list.get(2));*/

        Pair<String, Integer> pair = new Pair("Mango" , 10);
        String key = pair.getKey();
        Integer value = pair.getValue();
        System.out.println("Key: "+key+" Value: "+value);

    }
}
