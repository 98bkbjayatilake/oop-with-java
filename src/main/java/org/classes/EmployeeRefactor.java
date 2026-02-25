package org.classes;

public class EmployeeRefactor {
    /*
     * If this field is changed to private, it cannot be accessed directly
     * from outside the EmployeeRefactor class (for example, from the main method).
     * Attempting to access it directly will result in a compilation error.
     * This enforces encapsulation.
     */
    private int baseSalary;
    private int hourlyRate;

    public int calculateWage(int extraHours){
        return baseSalary + (hourlyRate * extraHours);
    }

    public void setBaseSalary(int baseSalary){
        /*
         * This method performs data validation before assigning a value
         * to the baseSalary field.
         * We validate the parameter to ensure the salary is a valid value.
         */

        /*
         * If the baseSalary is less than or equal to zero, an exception is thrown.
         * The 'throw' statement raises an IllegalArgumentException,
         * which terminates the program execution unless it is handled elsewhere.
         */
        if (baseSalary <= 0)
          throw new IllegalArgumentException("Salary cannot be 0 or less.");
        /*
         * If the provided baseSalary value is valid,
         * it is assigned to the instance variable.
         * Invalid values are not stored.
         */
        this.baseSalary= baseSalary;
    }

    public  int getBaseSalary(){
        return baseSalary;
    }

    public  void setHourlyRate(int hourlyRate){

        /*
         * Validate the hourlyRate to ensure it is greater than zero.
         * An exception is thrown if an invalid value is provided.
         */
        if (hourlyRate <= 0)
            throw new IllegalArgumentException("Hourly Rate cannot be 0 or negative");
        this.hourlyRate = hourlyRate;
    }

    public int getHourlyRate(){
        return  hourlyRate;
    }

    public int calculateWageRefactor(int extraHours){
        return baseSalary + (hourlyRate * extraHours);
    }

}
