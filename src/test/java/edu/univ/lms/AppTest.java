package edu.univ.lms;

import org.junit.jupiter.api.*;
import java.io.*;

class AppTest {

  private final PrintStream originalOut = System.out;
  private final InputStream originalIn = System.in;
  private ByteArrayOutputStream out;

  @BeforeEach
  void setup() {
    out = new ByteArrayOutputStream();
    System.setOut(new PrintStream(out));
  }

  @AfterEach
  void restore() {
    System.setOut(originalOut);
    System.setIn(originalIn);
  }

  @Test
  void testFullFlow_ExitDirectly() {
    String input = "0\n"; // choose Exit immediately
    System.setIn(new ByteArrayInputStream(input.getBytes()));

    App.main(new String[]{});

    String output = out.toString();
    Assertions.assertTrue(output.contains("Library System"));
    Assertions.assertTrue(output.contains("Goodbye!"));
  }

  @Test
  void testLogin_FailThenExit() {
    String input =
            "1\n" +       // Login
                    "unknown\n" +
                    "123\n" +
                    "0\n";        // Exit

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    App.main(new String[]{});

    String output = out.toString();
    Assertions.assertTrue(output.contains("User not found"));
    Assertions.assertTrue(output.contains("Goodbye"));
  }

  @Test
  void testLoginSuccess_AndLogout() {
    String input =
            "1\n" +
                    "mohammad\n" +
                    "12345\n" +
                    "6\n" +  // Logout
                    "0\n";   // Exit

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    App.main(new String[]{});

    String output = out.toString();
    Assertions.assertTrue(output.contains("Logged in successfully"));
    Assertions.assertTrue(output.contains("Logged out."));
  }

  @Test
  void testSearchBorrowLogoutFlow() {
    String input =
            "1\n" +           // Login
                    "mohammad\n" +
                    "12345\n" +
                    "1\n" +           // Search
                    "Clean\n" +
                    "2\n" +           // Borrow
                    "111\n" +
                    "6\n" +           // Logout
                    "0\n";            // Exit

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    App.main(new String[]{});

    String outStr = out.toString();

    Assertions.assertTrue(outStr.contains("Logged in successfully"));
    Assertions.assertTrue(outStr.contains("Borrow result"));
    Assertions.assertTrue(outStr.contains("Logged out"));
  }

  @Test
  void testOverdueAndPayFineFlow() {
    String input =
            "1\n" +             // Login
                    "mohammad\n" +
                    "12345\n" +
                    "2\n" +             // Borrow item
                    "111\n" +
                    "7\n" +             // Force overdue
                    "4\n" +             // View overdue report
                    "3\n" +             // Pay fine
                    "100\n" +           // Pay full fine
                    "6\n" +             // Logout
                    "0\n";              // Exit

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    App.main(new String[]{});

    String result = out.toString();

    Assertions.assertTrue(result.contains("overdue"));
    Assertions.assertTrue(result.contains("Your current fine balance"));
    Assertions.assertTrue(result.contains("Payment successful"));
  }
}
