package org.classes;

/*
 * This class demonstrates how the Browser class is used.
 *
 * Notice that the main class only interacts with the navigate() method.
 * It does NOT have access to findIpAddress() or sendHttpRequest().
 *
 * This reduces coupling because:
 * - The main class depends only on the public interface.
 * - Changes inside Browser (like modifying parameters or logic)
 *   will not break the main class.
 */
public class BrowserMain {
    public static void main(String[] args) {

        var browser = new Browser();

        // The main class only needs to call navigate().
        // Internal implementation details are hidden.
        browser.navigate("www.yahoo.com");
    }
}
