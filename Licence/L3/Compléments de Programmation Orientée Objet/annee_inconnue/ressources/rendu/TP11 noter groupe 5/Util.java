package course;

import java.util.Random;

public class Util {

  private Util() {}

  private static Random gen = new Random(System.currentTimeMillis());
  private static long bound = 5000;

  public static void sleepRandom() throws InterruptedException {
    Thread.sleep(gen.nextLong(bound));
  }
}
