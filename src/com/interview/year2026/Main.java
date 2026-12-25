package com.interview.year2026;

import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        /*Employee e1 = new Employee();
        e1.id = 10;
        e1.name = "Dharmendra";
        e1.age = 40;

        Employee e2 = new Employee();
        e2.id = 2;
        e2.name = "Sachin";
        e2.age = 38;

        Employee e3 = new Employee(3, "Raj", 10);
        Employee e4 = new Employee(4, "Gopal", 5);

        System.out.println(e1.equals(e2));

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);
        employeeList.add(e4);

        System.out.println("Before Sorting ::"+ employeeList.toString());*/

        /*Collections.sort(employeeList, (a,b) ->{
            if(a.id == b.id){
                return 0;
            }else if( a.id > b.id){
                return 1;
            }else{
                return -1;
            }
        });
        System.out.println("After Sorting Using Comparator::"+employeeList.toString());*/

        /*Collections.sort(employeeList);
        System.out.println("After Sorting Using Comparable::"+employeeList.toString());*/

        List<String> names = Arrays.asList("Ram", "Shyam","Gopal");

        names.forEach(new Consumer<String>() {
            @Override
            public void accept(String name) {
                System.out.println(name);
            }
        });

        names.forEach(name -> System.out.println(name));


        List<User> users = Arrays.asList(
                new User(1, "robin"),
                new User(1, "ram")
        );

        Collections.sort(users, new Comparator<User>() {
            @Override
            public int compare(User o1, User o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });

        users.sort((u1, u2) -> u1.getName().compareTo(u2.getName()));

        List<User> activeUsers = users.stream()
                .filter(user -> user.isActive() )
                .sorted(Comparator.comparing(User::getName))
                .collect(Collectors.toList());

        // Optional


    }

    /*public List<String> getAdultUserNames(List<User> users) {
        return Optional.ofNullable(users)
                .map(list -> list.stream()
                                .filter(u -> u.getId() >= 18)
                                .map(User::getName)
                                .toList()).orElseThrow(null);
    }*/


}
