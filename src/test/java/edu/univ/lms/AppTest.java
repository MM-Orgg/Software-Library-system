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
    String input = """
                0
                """;

    System.setIn(new ByteArrayInputStream(input.getBytes()));
    App.main(new String[]{});

    String output = out.toString();

    Assertions.assertTrue(output.contains("Library System"));
    Assertions.assertTrue(output.contains("Goodbye!"));
  }

  @Test
  void testLogin_FailThenExit() {
    String input = """
                1
                unknown
                123
                0
                """;

    System.setIn(new ByteArrayInputStream(input.getBytes()));
    App.main(new String[]{});

    String output = out.toString();

    Assertions.assertTrue(output.contains("User not found"));
    Assertions.assertTrue(output.contains("Goodbye"));
  }

  @Test
  void testLoginSuccess_AndLogout() {
    String input = """
                1
                mohammad
                12345
                6
                0
                """;

    System.setIn(new ByteArrayInputStream(input.getBytes()));
    App.main(new String[]{});

    String output = out.toString();

    Assertions.assertTrue(output.contains("Logged in successfully"));
    Assertions.assertTrue(output.contains("Logged out."));
  }

  @Test
  void testSearchBorrowLogoutFlow() {
    String input = """
                1
                mohammad
                12345
                1
                Clean
                2
                111
                6
                0
                """;

    System.setIn(new ByteArrayInputStream(input.getBytes()));
    App.main(new String[]{});

    String outStr = out.toString();

    Assertions.assertTrue(outStr.contains("Logged in successfully"));
    Assertions.assertTrue(outStr.contains("Borrow result"));
    Assertions.assertTrue(outStr.contains("Logged out"));
  }

  @Test
  void testOverdueAndPayFineFlow() {
    String input = """
                1
                mohammad
                12345
                2
                111
                7
                4
                3
                100
                6
                0
                """;

    System.setIn(new ByteArrayInputStream(input.getBytes()));
    App.main(new String[]{});

    String result = out.toString();

    Assertions.assertTrue(result.contains("overdue"));
    Assertions.assertTrue(result.contains("Your current fine balance"));
    Assertions.assertTrue(result.contains("Payment successful"));
  }
}
