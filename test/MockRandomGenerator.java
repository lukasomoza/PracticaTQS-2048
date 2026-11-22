
public class MockRandomGenerator extends RandomGenerator{
	private int[] values;       // valores que devolverá nextInt, en orden
    private int index = 0;      // posición del siguiente valor

    public MockRandomGenerator(int... values)   // int... = se le pueden pasar tantos números como queráis
    {
        this.values = values;
    }

    @Override
    public int nextInt(int number)
    {
        int value = values[index++];
        assert value >= 0 && value < number;    // el valor tiene que estar dentro del rango que pide Game
        return value;
    }
}
