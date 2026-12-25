package com.interview.year2026;

public class Employee implements Comparable{
    int id;
    String name;
    int age;

    Employee(){

    }
    Employee(int id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        Employee e = (Employee) obj;
        if (e.id == this.id && e.name.equals(this.name)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return id +" "+ name +" "+ age;
    }

    @Override
    public int compareTo(Object o) {
        if(this.age == age){
            return 0;
        } else if (this.age > age) {
            return 1;
        }else {
            return -1;
        }
    }
}

