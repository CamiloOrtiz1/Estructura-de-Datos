package conjuntistas;

public class NodoAVL {
    
    // Atributos de NodoAVL
    private Comparable elem;
    private int altura;
    private NodoAVL izquierdo;
    private NodoAVL derecho;
    
    // Constructor 
    public NodoAVL(Comparable elem, NodoAVL izquierdo, NodoAVL derecho) {
        this.elem = elem;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
        this.altura = 0;
    }

    public Comparable getElem() {
        return elem;
    }

    public void setElem(Comparable elem) {
        this.elem = elem;
    }

    public int getAltura() {
        return altura;
    }

    public void recalcularAltura() {
        this.altura = calcularAltura(this);
    }
    
    private int calcularAltura(NodoAVL nodo) {
        int alt = -1;
        if (nodo != null) {
            int altIzq = calcularAltura(nodo.getIzquierdo()) + 1;
            int altDer = calcularAltura(nodo.getDerecho()) + 1;
            alt = Math.max(altIzq, altDer);
        }
        return alt;
    }

    public NodoAVL getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAVL izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAVL getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAVL derecho) {
        this.derecho = derecho;
    }
}
