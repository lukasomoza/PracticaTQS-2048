
//Clase que representa un bloque y sus funcionalidades

public class Block {
	private final int value;                       //valor del bloque
	
	public Block()
	{
		this.value = 0;
	}
	
	public Block(int value);
	
	public int getValue() { return this.value; }
	
	public boolean canMergeWith(Block other);      //este bloque es fusionable con otro bloque?
	public boolean isEmpty();                      //este bloque es 0?
	
	@Override
	public boolean equals(Object o);                //mismo objeto, mismo numero o diferente?
	
	@Override
	public int hashCode();
	
	private boolean invariant();
	private static boolean isPowerOfTwo(int n) { return false; }    // 2, 4, 8, 16, 32...
	
	
}
