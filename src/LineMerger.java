
import java.util.ArrayList;
import java.util.List;

//Desplaza y fusiona una linea de bloques del tablero hacia el lado izquierdo(posicion 0)
//Recibe linea y solo se encarga de mergearla, le da igual la "Direction"

public class LineMerger {
    public MergeResult mergeLine(Block[] line);      //Mergea linea y devuelve linea nueva, si ha cambiado y puntos 

    private List<Block> compress(Block[] line)       //Devuelve lista solo con bloques no vacios de la linea
    {
    	List<Block> result = new ArrayList<>();

    	if(line == null)
    		return result;
    	
    	for(int i = 0; i < line.length; i++)
    	{
    		if(!line[i].isEmpty())     //comprobamos que el value del block no sea un 0
    		{
    			result.add(line[i]);   //añadimos al result
    		}
    	}
    	return result;
    }
    
    
    public List<Block> getCompress(Block[] line)
    {
    	return compress(line);
    }
} 
