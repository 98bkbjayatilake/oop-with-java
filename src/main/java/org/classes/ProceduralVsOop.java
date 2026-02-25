package org.classes;

public class ProceduralVsOop {

    public static void main(String[] args) {
        /*
         * We begin by writing code using the procedural programming paradigm,
         * which focuses on procedures rather than objects.
         *
         * We will then examine its limitations and refactor the code
         * using object-oriented techniques to demonstrate the benefits of OOP.
         */

        /*
         * Example problem:
         * Write a program to calculate the wage of an employee.
         *
         * For simplicity, all values are declared as integers.
         * This allows us to focus on programming concepts rather than data type optimization.
         */
        int baseSalary = 50_000;
        int extraHours = 10;
        int hourlyRate = 20;

        /*
         * This method calculates the total wage of an employee.
         *
         * Note:
         * The main method is declared as static, so this method must also be static
         * in order to be called directly from main.
         */
        int wage = calculateWage(baseSalary, extraHours,hourlyRate);
        System.out.println(wage);//output: 50200

    }

    public static int calculateWage(
            int baseSalary,
            int extraHours,
            int hourlyRate
    ){
        return baseSalary + (hourlyRate * extraHours);
    }
    /*
     * What is wrong with this code?
     * Technically nothing—this is a simple and valid program.
     * However, problems arise when the program grows and new features are added.
     * The main method can quickly become very large ("fat"),
     * containing many variables and method calls
     *
     */

    /*
     * Even if we extract logic into multiple methods (like calculateWage),
     * the class itself still becomes overloaded with procedures and variables.
     *
     * This style of coding is known as procedural programming:
     *  - A collection of variables
     *  - A collection of procedures (methods)
     *  - Procedures operate on data passed as parameters
     */

     /*
      * A common misconception is that using Java classes automatically
     * means object-oriented programming. OOP involves specific principles
     * (encapsulation, abstraction, inheritance, polymorphism),
     * not just classes and objects
     *
     * The code above is procedural programming,
     * even though it is written inside a Java class.
     */

    /*
     * One clear symptom of procedural code is methods with many parameters.
     *
     * In this example, calculateWage has only three parameters, which is manageable.
     * However, in real-world procedural code, it is common to see methods
     * with five, ten, or even more parameters.
     *
     * This is a strong indicator that object-oriented design is not being applied.
     */

    /*
     * Problems with procedural programming:
     *
     * 1. Poor maintainability:
     *    Large methods and classes are difficult to understand and modify.
     *    A small change can cause unexpected bugs in multiple places.
     *
     * 2. Low reusability:
     *    Functions depend heavily on specific parameters.
     *    Reusing them in other programs often requires copying and modifying code.
     *
     * 3. Spaghetti code:
     *    Code becomes tightly coupled and interconnected,
     *    making it difficult to refactor or extend safely.
     */
}


