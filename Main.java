package main;

import models.*;
import interfaces.*;

public class Main {
    public static void main(String[] args) {

        Human h1 = new Student("Physics", 3.5f, "Arthur", 19, true, "Central Univ");

        Employee e1 = new Employee("Manager", 3000.0, "Robert", 40, false);

        ILearning learnRef = new Student("Math", 4.0f, "Emma", 20, true, "East Campus");
        IProfessional workRef = new Employee("Developer", 4500.0, "Alice", 28, false);
        ILearning trainRef = new Employee("Analyst", 2000.0, "John", 25, false);


        System.out.println("=== STUDENT TEST (Human Ref) ===");
        h1.displayBasicInfo();
        System.out.println(h1.getDailyAction());

        System.out.println("=== EMPLOYEE TEST (Direct Ref) ===");
        e1.displayBasicInfo();
        e1.completeProject();
        e1.attendMeeting();
        e1.studyMaterials();
        System.out.println(e1.getDailyAction());

        System.out.println("=== STUDENT TEST (Interface Ref) ===");
        learnRef.studyMaterials();
        learnRef.passTest();

        System.out.println("=== WORK TEST (Interface Ref) ===");
        workRef.completeProject();
        workRef.attendMeeting();

        System.out.println("=== FINAL METHOD TEST ===");
        Student s = (Student) h1;
        s.showBrief();
    }
}