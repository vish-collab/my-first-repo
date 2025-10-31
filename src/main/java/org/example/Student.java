package org.example;


public class Student {
    String name;
    int rollno;
    Student(){

    }
    Student(int rollno){
        this. rollno=rollno;
    }
    public void walk(){
        System.out.println("I can walk");
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollno=" + rollno +
                '}';
    }


}
