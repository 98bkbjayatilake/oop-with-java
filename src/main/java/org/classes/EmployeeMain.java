package org.classes;

/**
 * Application entry point.
 * Demonstrates object-oriented usage of the Employee class.
 */
public class EmployeeMain {
    public static void main(String[] args) {

        /*
         * Create an Employee object.
         * The object represents a real employee with its own state.
         */
        var employee=new Employee();

        /*
         * Initialize employee data.
         * These values now belong to the object instead of being local variables.
         */
        employee.baseSalary= 50_000;
        employee.hourlyRate =20;

        /*
         * Invoke behavior on the object.
         * Only extraHours is passed because other required data
         * is already encapsulated within the Employee object.
         */
        int wage=employee.calculateWage(10);
        System.out.println(wage);

        /*
         * Compared to the procedural version, the main method is now
         * cleaner, more readable, and easier to maintain.
         */
    }
}
