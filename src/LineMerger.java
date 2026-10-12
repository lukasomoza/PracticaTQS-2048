import java.util.ArrayList;
import java.util.List;

//Desplaza y fusiona una linea de bloques del tablero hacia el lado izquierdo(posicion 0)
//Recibe linea y solo se encarga de mergearla, le da igual la "Direction"

public class LineMerger {
    public MergeResult mergeLine(Block[] line);      //Mergea linea y devuelve linea nueva, si ha cambiado y puntos 

    private List<Block> compress(Block[] line);      //Devuelve lista solo con bloques no vacios de la linea
    
    public List<Block> getCompress(Block[] line);
    
    
} 