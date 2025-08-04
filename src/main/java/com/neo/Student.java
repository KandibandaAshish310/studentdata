package com.neo;

public class Student {
    String name;
    int math, science, english, social, computer;
    int total;
    String statusMath, statusScience, statusEnglish, statusSocial, statusComputer;
    String overallStatus;

    // Constructor
    public Student(String name, int math, int science, int english, int social, int computer) {
        this.name = name;
        this.math = math;
        this.science = science;
        this.english = english;
        this.social = social;
        this.computer = computer;


        statusMath = (math >= 35) ? "Pass" : "Fail";
        statusScience = (science >= 35) ? "Pass" : "Fail";
        statusEnglish = (english >= 35) ? "Pass" : "Fail";
        statusSocial = (social >= 35) ? "Pass" : "Fail";
        statusComputer = (computer >= 35) ? "Pass" : "Fail";


        total = math + science + english + social + computer;


        if (math >= 35 && science >= 35 && english >= 35 && social >= 35 && computer >= 35) {
            overallStatus = "PASS";
        } else {
            overallStatus = "FAIL";
        }
    }

    public void printReport() {
        System.out.println("------ Report for " + name + " ------");
        System.out.println("Math: " + math + "/100 -> " + statusMath);
        System.out.println("Science: " + science + "/100 -> " + statusScience);
        System.out.println("English: " + english + "/100 -> " + statusEnglish);
        System.out.println("Social: " + social + "/100 -> " + statusSocial);
        System.out.println("Computer: " + computer + "/100 -> " + statusComputer);
        System.out.println("Total Marks: " + total + "/500");
        System.out.println("Overall Result: " + overallStatus + "\n");
    }
}
