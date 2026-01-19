package org.classes;

public class Main {
    public static void main(String[] args) {
       /*
        * Here we are instantiating the TextBox class,
        * which means we are creating a new object (instance) of this class.
        *
        * Example:
        * TextBox textBox1 = new TextBox();
        *
        * Notice that the class name TextBox is repeated twice.
        * This makes the code slightly noisy and less readable.
        */

       /*
        * To improve readability, we can use the `var` keyword (introduced in Java 10).
        * With `var`, the Java compiler automatically infers the variable type
        * based on the expression on the right-hand side.
        *
        * In this case, the compiler knows that `new TextBox()` produces a TextBox object,
        * so `textBox1` is inferred as type TextBox.
        */
         var textBox1= new TextBox();

       /*
        * It is important to understand that `var` in Java is different from `var`
        * in languages like JavaScript.
        *
        * In JavaScript, a variable declared with `var` can hold values of different types.
        * In Java, variables are statically typed.
        *
        * This means that once the compiler determines the type of `textBox1`,
        * it cannot be changed for the rest of the program.
        *
        * Using `var` only makes the code shorter and cleaner;
        * it does not make Java dynamically typed.
        */

        textBox1.setText("Box 1");
        System.out.println(textBox1.text.toUpperCase());

       /*
       * What happens if we remove the line:
       * textBox1.setText("Box 1");
       *
       * If we try to print the `text` field without initializing it,
       * its value will be `null`.
       *
       * In Java, primitive types (such as int, boolean, and char)
       * are automatically initialized with default values.
       *
       * However, reference types (such as String objects)
       * are initialized to `null` by default.
       *
       * Calling a method on a null reference can cause a
       * NullPointerException, which may crash the program.
       *
       * To prevent this, we can initialize the `text` field
       * inside the TextBox class with an empty string.
       * This ensures that the field is never null.
       */

        var textBox2= new TextBox();
        textBox2.setText("Box 2");
        System.out.println(textBox2.text.toUpperCase());

       /* output:
        * BOX 1
        * BOX 2
        */

       /*
        * These two TextBox objects are completely independent of each other.
        *
        * Each object has its own data and its own state.
        * The first TextBox holds "BOX 1" as its state,
        * while the second TextBox holds "BOX 2".
        *
        * This demonstrates how objects created from the same class
        * can maintain separate states in memory.
        */
    }
}
