package testing;

import java.util.function.Supplier;

public class TestBench {

  private int passed = 0;
  private int successes = 0;

  /**
   * Runs the supplied test and compare its result with provided expected result. Increments the count of passed tests and, in case of success, the success count too.
   * @param <T> type of the result
   * @param test test to run
   * @param expected expected result that must match the result obtained by running the test to succeed
   */
  public <T> void run(Supplier<T> test, T expected) {
    passed++;
    System.out.print("Test number " + passed + " -> ");
    try {
      var result = test.get();
      if (result.equals(expected)) {
        successes++;
        System.out.println("SUCCESS");
      } else {
        System.out.printf(
          "FAILURE: expected %s but got %s\n",
          expected,
          result
        );
      }
    } catch (Exception e) {
      System.out.printf(
        "FAILURE: expected %s but got exception %s\n",
        expected,
        e
      );
    }
  }

  /**
   * Runs the supplied test (expected to crash) and if it ends with an exception, compare its class with expected exception class. Increments the count of passed tests and, in case of success, the success count too.
   * @param test test to run
   * @param expected expected exception class
   */
  public void runForException(
    Supplier<?> test,
    Class<? extends Exception> expected
  ) {
    passed++;
    System.out.print("Test number " + passed + " -> ");
    try {
      var result = test.get();
      System.out.printf(
        "FAILURE: expected exception %s but got result %s instead\n",
        expected,
        result
      );
    } catch (Exception e) {
      if (e.getClass().equals(expected)) {
        successes++;
        System.out.println("SUCCESS");
      } else {
        System.out.printf(
          "FAILURE: expected exception %s but got exception %s instead\n",
          expected,
          e.getClass()
        );
      }
    }
  }

  @Override
  public String toString() {
    return String.format("[%s/%s]", successes, passed);
  }
}
