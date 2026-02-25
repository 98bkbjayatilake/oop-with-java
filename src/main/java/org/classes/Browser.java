package org.classes;

/*
 * The Browser class demonstrates how to reduce coupling
 * by exposing only essential behavior and hiding internal logic.
 *
 * External classes interact only with the public navigate() method.
 * All supporting operations are kept private to protect the class
 * from unnecessary external dependencies.
 *
 * This design follows the principles of encapsulation
 * and low coupling in Object-Oriented Programming.
 */
public class Browser {

    /*
     * Provides a high-level operation for navigating to a web address.
     *
     * The caller does not need to know how navigation is performed.
     * All internal processing details are hidden within this class.
     *
     * By exposing only this method, we ensure that external classes
     * remain unaffected if internal logic changes in the future.
     */
    public void navigate(String address ){

        String ip = findIpAddress(address, true);
        String html = sendHttpRequest(ip);

        System.out.println(html);

    }

    /*
     * Private helper method used internally by the Browser class.
     *
     * This method is not accessible from outside the class.
     * Any changes to its parameters or implementation
     * will not impact external classes.
     *
     * Keeping this method private helps reduce coupling.
     */
    private String findIpAddress(String address,boolean cache) {
        return "127.0.0.1";
    }

    /*
     * Another internal helper method.
     *
     * This method supports the navigate() operation
     * and remains hidden from external classes.
     *
     * Since it is private, modifications here do not
     * introduce breaking changes in other parts of the system.
     */
    private String sendHttpRequest(String ip) {
        return "<html></html>";
    }

}
