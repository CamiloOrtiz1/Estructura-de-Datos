import conjuntistas.HeapMax;
import conjuntistas.HeapMin;

public class TestHeap {
    
    public static void main(String[] args) {
        HeapMin h1 = new HeapMin();
        h1.insertar(4);
        h1.insertar(2);
        h1.insertar(3);
        h1.insertar(7);
        h1.insertar(6);
        h1.insertar(9);
        h1.insertar(1);
        
        System.out.println(h1.toString());
        
        HeapMax h2 = new HeapMax();
        h2.insertar(4);
        h2.insertar(2);
        h2.insertar(3);
        h2.insertar(7);
        h2.insertar(6);
        h2.insertar(9);
        h2.insertar(1);
        System.out.println(h2.toString());
        h2.eliminarCima();
        System.out.println(h2.toString());
    }
}
