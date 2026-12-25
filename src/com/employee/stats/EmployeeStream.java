package com.employee.stats;

public class EmployeeStream {

    /*Record Employee(String name, String dept, double salary, int age){}

    public static void main(String[] args) {
        List<Employee> emps  = List.of(
                new Employee("Asha", "IT", 120000, 29),
                new Employee("Ravi",  "IT",     95000, 35),
                new Employee("Meera", "HR",     70000, 41),
                new Employee("Karan", "IT",    120000, 31),
                new Employee("Neha",  "Sales",  85000, 27),
                new Employee("Vikram","Sales",  99000, 38),
                new Employee("Pooja", "HR",     72000, 33)
        );

        // 1. Group by department -> count
        Map<String, Long> countByDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.counting()));
        System.out.println("Count By Dept ::"+ countByDept);
    }*/
}
