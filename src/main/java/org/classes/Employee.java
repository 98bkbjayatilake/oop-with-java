package org.classes;

/**
 * Represents an Employee entity.
 *
 * This class demonstrates the first principle of Object-Oriented Programming:
 * Encapsulation.
 *
 * Encapsulation means bundling data (fields) and the methods that operate on
 * that data into a single unit (class), and exposing behavior rather than
 * raw data.
 */
public class Employee {

    /*
     * In the procedural approach, employee-related data was stored as local
     * variables in the main method and passed to functions as parameters.
     *
     * In OOP, this data should belong to the object it represents.
     * Therefore, salary-related data is stored as fields of this class.
     */

    /** Base salary of the employee (assumed to be fixed). */
    public int baseSalary;

    /** Hourly rate for extra work (assumed to be fixed). */
    public  int hourlyRate;

    /*
     * The calculateWage method no longer requires multiple parameters because
     * baseSalary and hourlyRate are encapsulated within the object.
     * Only extraHours, which varies per calculation, is passed as a parameter.
     */

    public int calculateWage(int extraHours){
       return baseSalary + (hourlyRate * extraHours);
    }

    /*
     * Note:
     * Public fields expose internal data and weaken encapsulation.
     * This will be improved later using private fields and constructors.
     */
}
