package org.classes;

public class TextBox {
    /*
     * This class contains three members:
     * 1. A field to store the text inside the TextBox
     * 2. A method to set the text value
     * 3. A method to clear the text */

    /*
     * Field:
     * This String field stores the text of the TextBox.
     *
     * Since String is a reference type, initializing it with an empty string
     * ensures that it is never null and helps prevent NullPointerException.
      */
    public String text = "";

    /*
     * This method sets the value of the text field.
     *
     * The return type is void because this method does not return any value.
     * Instead, it updates the state of the current object.
     *
     * The parameter name `text` is the same as the field name.
     * In such situations, we use the `this` keyword to refer
     * to the field of the current object.
     */
    public void setText(String text){
       this.text = text;
    }

    /*
     * This method clears the text inside the TextBox.
     *
     * It does not take any parameters and simply resets
     * the text field to an empty string.
     */
    public void clear(){
        /*
         * In this case, the `this` keyword is not required
         * because there is no parameter named `text`.
         *
         * The compiler clearly understands that `text`
         * refers to the field declared in this class.
         */
        text = "";
    }
}
