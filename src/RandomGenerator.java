import java.util.Random;

public class RandomGenerator {
	 private Random random = new Random();

	    //devuelve un número entre 0 y number-1
	    public int nextInt(int number) { return random.nextInt(number); }
}
