import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Desplaza y fusiona una linea de bloques del tablero hacia el lado izquierdo(posicion 0)
//Recibe linea y solo se encarga de mergearla, le da igual la "Direction"

public class LineMerger implements Merger {
    public MergeResult mergeLine(Block[] line)      //Mergea linea y devuelve linea nueva, si ha cambiado y puntos 
    {

    	List<Block> lineCompressed = getCompress(line);   //Comprimimos la linea hacia la izquierda
    	List<Block> merged = new ArrayList<>();           //List de blocks unidos porque estaban al lado y se juntan sumandose
    	int points = 0;
    	
    	for(int i = 0; i < lineCompressed.size(); i++)    //Recorremos la compressio de la linea 
    	{
    		//Comprobamos 1.que el siguiente elemento no sea fuera del line compressed, 2. que los dos bloques comprimidos son iguales
    		if(i + 1 < lineCompressed.size() && lineCompressed.get(i).canMergeWith(lineCompressed.get(i + 1)))
    		{
    			//añadimos un nuevo bloque: resultado de la compresion de los 2 bloques iguales
    			merged.add(new Block(lineCompressed.get(i).getValue() * 2));
    			points += lineCompressed.get(i).getValue() * 2;    //se suman los puntos respectivos, resultado de la union de los 2 bloques
    			i++;       //saltamos de elemento 2 veces porque el siguiente al que estamos verificando ahora ya esta mergeado
    		}
    		else
    		{
    			merged.add(lineCompressed.get(i));    //no son iguales, solo se añade a la nueva linea
    		}
    	}
    	while (merged.size() < line.length) 
    	{
            merged.add(new Block());    //añadimos bloques a la nueva linea para llenarla de 0s, lugares vacios
        }

    	Block[] lineResult = merged.toArray(new Block[0]);

        //si hay cambios entre las lineas se retorna true y se pasara como parametro al MergeResult que retornemos
        boolean changed = !Arrays.equals(line, lineResult);

        return new MergeResult(lineResult, points, changed);
    }
    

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
