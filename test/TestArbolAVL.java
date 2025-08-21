
import conjuntistas.ArbolAVL;

public class TestArbolAVL {
    
    public static void main(String[] args) {
        ArbolAVL a = new ArbolAVL();
        a.insertar("ARGENTINA");
        a.insertar("COLOMBIA");
        a.insertar("CANADA");
        a.insertar("CHILE");
        System.out.println(a.toString());
    }
    
}
