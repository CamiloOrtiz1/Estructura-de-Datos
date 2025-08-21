import conjuntistas.*;
import lineales.dinamicas.Lista;

public class TestArbolBB {
    
    public static void main(String[] args) {
        ArbolBB a = new ArbolBB();
        a.insertar(20);
        a.insertar(12);
        a.insertar(24);
        a.insertar(7);
        a.insertar(14);
        a.insertar(22);
        a.insertar(34);
        a.insertar(3);
        a.insertar(10);
        a.insertar(17);
        a.insertar(31);
        System.out.println(a.toString());
        System.out.println("ListarMayoresQue");
        Lista lista = a.listarMayoresQue(9, 12);
        System.out.println(lista.toString());
        System.out.println("\nListarMenores");
        Lista m = a.listarMenores(20);
        System.out.println(m.toString());
        /*
        ArbolBB a = new ArbolBB();
        a.insertar(56);
        a.insertar(13);
        a.insertar(7);
        a.insertar(24);
        a.insertar(15);
        a.insertar(78);
        a.insertar(100);
        System.out.println(a.toString());
        ArbolBB clon = a.clonarParteInvertida(13);
        System.out.println(clon.toString());
        */
        ArbolBB arbol = new ArbolBB();
        
        ////////// insertar elementos validos
        arbol.insertar(8);
        arbol.insertar(3);
        arbol.insertar(10);
        arbol.insertar(1);
        arbol.insertar(6);
        arbol.insertar(14);
        arbol.insertar(13);
        arbol.insertar(9);
        System.out.println(arbol.toString());
        System.out.println("Listar mayor igual:");
        Lista l = arbol.listarMayorIgual(6);
        System.out.println(l.toString());
       
        System.out.println(arbol.toString());
        System.out.println(arbol.minimoElem());
        System.out.println(arbol.maximoElem());
        System.out.println("Eliminar Minimo.");
        arbol.eliminarMinimo();
        System.out.println(arbol.toString());
        //Lista l = arbol.listarRango(3, 9);
        System.out.println(l.toString());
        ////////// metodo eliminar con hojas
        /*arbol.eliminar(6);
        System.out.println(arbol.toString());
        arbol.eliminar(14);
        System.out.println(arbol.toString()); 
        arbol.eliminar(10);
        System.out.println(arbol.toString());
        arbol.eliminar(8);
        System.out.println(arbol.toString());
        Lista lista = arbol.listar();
        System.out.println(lista.toString());
        /*
        ////////// insertar elementos no validos
        System.out.println("Casos para insertar elementos que ya existen en el ABB");
        System.out.println(arbol.insertar(5));
        System.out.println(arbol.insertar(9));
        System.out.println(arbol.insertar(1));
        System.out.println(arbol.insertar(4));
        
        ////////// metodo pertenece 
        System.out.println("Caso 1: elem 4. Espera true --> " + arbol.pertenece(4));
        System.out.println("Caso 2: elem 1. Espera true --> " + arbol.pertenece(1));
        System.out.println("Caso 3: elem 10. Espera false --> " + arbol.pertenece(10));
        System.out.println("Case 4: elem 2. Espera true --> " + arbol.pertenece(2));
        */
    }
    
}
