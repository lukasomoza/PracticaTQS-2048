
public class MockRandomGenerator extends RandomGenerator{
	int[] values = {};    //de momento vacio, testeando veremos los casos que debemos probar
	private int index = 0;
	
	public int nextInt(int number)
	{
		int value = values[index++];
		assert value >= 0 && value < number;
		return value++;
	}
}
