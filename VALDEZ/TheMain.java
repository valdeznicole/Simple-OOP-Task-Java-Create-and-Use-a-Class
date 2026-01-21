/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package the.main;

/**
 *
 * @author BED
 */
public class TheMain {

    public static void main(String[] args) {

        System.out.println("Student Information");
        System.out.println("-------------------");

        // Create first Student object
        Student student1 = new Student();
        student1.name = "Kristel Hewe";
        student1.age = 20;
        student1.course = "BSIT";

        // Create second Student object
        Student student2 = new Student();
        student2.name = "Nicole Valdez";
        student2.age = 19;
        student2.course = "BSIT";

        // Display information
        student1.displayInfo();
        student2.displayInfo();
    }
}