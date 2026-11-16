import java.util.ArrayList;
import java.util.List;

//Mock hecho a mano de LineMerger: devuelve resultados preparados y apunta las llamadas que recibe

public class MockLineMerger implements Merger {
        private List<MergeResult> respuestas;           //lo que devolverá en cada llamada, en orden
        private List<Block[]> lineasRecibidas;          //líneas que le ha pasado Board

        public MockLineMerger(List<MergeResult> respuestas) {
                this.respuestas = respuestas;
                this.lineasRecibidas = new ArrayList<>();
        }

        @Override
        public MergeResult mergeLine(Block[] line) {
                lineasRecibidas.add(line);                  //apuntamos la línea recibida
                return respuestas.get(lineasRecibidas.size() - 1);   //devolvemos la respuesta de esta llamada
        }

        public int getLlamadas() { return lineasRecibidas.size(); }
        public Block[] getLineaRecibida(int n) { return lineasRecibidas.get(n); }
}
