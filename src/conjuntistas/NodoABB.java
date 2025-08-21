package conjuntistas;

public class NodoABB {
    
    // Atributos de Nodo Arbol Binario Busqueda
    private Comparable elem;
    private NodoABB izquierdo;
    private NodoABB derecho;

    // Constructor de Nodo ABB
    public NodoABB(Comparable elem, NodoABB izquierdo, NodoABB derecho) {
        this.elem = elem;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
    }
    
    // Constructor de Nodo ABB solamente con el elemento
    public NodoABB(Comparable elem) {
        this.elem = elem;
    }

    public Comparable getElem() {
        return elem;
    }

    public void setElem(Comparable elem) {
        this.elem = elem;
    }

    public NodoABB getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoABB izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoABB getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoABB derecho) {
        this.derecho = derecho;
    }
    
    
}
