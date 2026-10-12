
public class Block {
	private final int valor;
	
	public Block();
	public Block(int valor);
	
	public int getValor();
	public void setValor(int valor);
	
	public boolean canMergeWith(Block other);
	public boolean isEmpty();
	
	
	@Override
	public boolean equals(Object o);
	
	
	@Override
	public int hashCode();
	
	
	private boolean invariant();
	
	
}
