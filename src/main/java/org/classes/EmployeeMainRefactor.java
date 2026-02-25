package org.classes;

public class EmployeeMainRefactor {
    public static void main(String[] args) {

        var employee=new Employee();
        employee.baseSalary= -1;
        employee.hourlyRate =20;
        int wage=employee.calculateWage(10);
        System.out.println(wage);

        /*
         * Assigning zero or negative values to baseSalary puts the object
         * in an invalid state and produces incorrect results.
         * Since values may come from user input, validation is required.
         */

        /*
         * Validating data outside the class using if-statements causes
         * repeated logic wherever the object is used.
         */

        /*
         * Encapsulation solves this by hiding the baseSalary field
         * and performing validation inside setter methods.
         * This ensures the object always remains in a valid state.
         */

    var employeeRefactor = new EmployeeRefactor();
    employeeRefactor.setBaseSalary(50_000);
    employeeRefactor.setHourlyRate(20);
    int wageRefactor=employeeRefactor.calculateWageRefactor(10);
        System.out.println(wageRefactor);
    }
}
