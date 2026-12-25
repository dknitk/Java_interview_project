package com.interview.year2026;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeStreams {

    record Employee(String name, String dept, double salary, int age){

        // Compact constructor - validation / normilization
        public Employee {
            if(salary < 0) throw new IllegalArgumentException("salary < 0");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name Required");
            dept = dept.trim().toUpperCase();
            if(age < 18) throw new IllegalArgumentException("Must be >= 18");
        }
        public boolean isSenior(){
            return age > 40;
        }
        public static Employee intern(String name, String dept){
            return new Employee(name, dept, 30_000, 22);
        }
    }
    public static void main(String[] args) {
        var intern = Employee.intern("Zoya", "eng");
        System.out.println("Intern: "+ intern);

        List<Employee> employees = List.of(
                new Employee("Amit", "IT", 90000, 28),
                new Employee("Neha", "IT", 95000, 32),
                new Employee("Raj", "HR", 70000, 45),
                new Employee("Priya", "HR", 72000, 29),
                new Employee("Vikram", "Finance", 110000, 35),
                new Employee("Anjali", "Finance", 115000, 38),
                new Employee("Suresh", "IT", 85000, 42),
                new Employee("Kavita", "IT", 95000, 28)
        );

        // 1. Group By Department
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept));
        System.out.println("1. Group By Dept: "+ byDept);

        // 2. Count By Department

        Map<String, Long> countByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, Collectors.counting()));
        System.out.println("2. Count By Department: "+ countByDept);

        // 3. Average Salary By Deparment
        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, Collectors.averagingDouble(Employee::salary)));
        System.out.println("3. Average Salary By Department: "+ avgSalaryByDept);

        // 4. Highest Salary by Department
        Map<String, Optional<Employee>> maxByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::salary))));
        System.out.println("4. Highest Salary By Department: "+maxByDept);

        //5. Highest Paid Employee
        Employee highestSalary = employees.stream()
                .max(Comparator.comparingDouble(Employee::salary)).orElseThrow();
        System.out.println("5. Highest Salary: "+highestSalary);

        //6. 2nd Highest Salary
        Employee secondHighest = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .skip(1).findFirst().orElseThrow();

        System.out.println("6. Second Highest Salary: "+secondHighest);

        //7. Sort By Salary Desc, then ASC
        List<Employee> sorted =  employees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed().thenComparingInt(Employee::age)).toList();
        System.out.println("7. Sorted Salary and age: "+ sorted);

        // 8. Names of the employees with Slaary > 90000
        List<String> highEarner = employees.stream()
                .filter(e -> e.salary() > 90000)
                .map(Employee::name)
                .toList();
        System.out.println("8. High Earner: "+ highEarner);

        //9. Department with highest average Salary
        String topAvgDept = avgSalaryByDept.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse("");
        System.out.println("9. Top Average Department: "+ topAvgDept);

        // 10. Top 3 highest paid Employee
        List<Employee> top3Employee = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .limit(3).toList();
        System.out.println("10. Top 3 Employee: "+ top3Employee);

        //11. Partition By Age>30
        Map<Boolean, List<Employee>> partitionByAge = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.age() > 30));
        System.out.println("11. Partition By Age: "+ partitionByAge);

        // 12. Salary Sum By department
        Map<String, Double> totalByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        Collectors.summingDouble(Employee::salary)));
        System.out.println("12. Salary sum by Department: "+ totalByDept);

        // Deconstruction via pattern matching (Java 21)
        if(secondHighest instanceof Employee(var n, var d, var s, var a)){
            System.out.println(n + "in "+d);
        }

    }


}
