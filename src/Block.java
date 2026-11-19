
//Clase que representa un bloque y sus funcionalidades

public class Block {
	private final int value;                       //valor del bloque
	
	public Block()
	{
		this.value = 0;
	}
	
	public Block(int value)
	{
		assert value == 0 || isPowerOfTwo(value);    //precondicion
		this.value = value; 	
		assert invariant();     //comprobamos invariant
	}  
	
	public int getValue() { return this.value; }
	
	public boolean canMergeWith(Block other)    //este bloque es fusionable con otro bloque?
	{
		if(other == null)
			return false;
		
		if(other.getValue() == this.value && other.getValue() != 0)
			return true;
		return false;
	}
	
	public boolean isEmpty()	                 //este bloque es 0?
	{
		if(this.value != 0)
			return false;
		return true;
	}
	
	@Override
	public boolean equals(Object o)           //mismo objeto, mismo numero o diferente/diferente clase?
	{
		if(this == o)
			return true;
		if(!(o instanceof Block))
			return false;
		Block other = (Block) o;
		return other.value == this.value;
			
	}
	
	@Override
	public int hashCode() 
	{
		return Integer.hashCode(value);
	}
	 
	private boolean invariant()
	{
		 return value == 0 || isPowerOfTwo(value);
	}
	
	private static boolean isPowerOfTwo(int block)   // 2, 4, 8, 16, 32...
	{ 
		if(block < 2)
			return false;
		while(block % 2 == 0)    //bucle, ya que solo valen potencias de 2, no valen solo numeros pares
			block = block / 2;
		return block == 1;
	}    
	
	
}
