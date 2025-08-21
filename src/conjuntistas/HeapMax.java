package conjuntistas;

public class HeapMax {
    
    // Atributos de Heap Maximo
    private final Comparable[] heap;
    private int ultimo;
    private static final int TAMANIO = 20;
    
    // Constructor
    public HeapMax() {
        this.heap = new Comparable[TAMANIO];
        this.ultimo = 0;
    }
    
    // Recibe un elemento y lo inserta en el heap maximo
    public boolean insertar(Comparable nuevoElem) {
        boolean exito;
        
        if (this.ultimo >= this.TAMANIO) {
            exito = false;
        } else {
            this.heap[++this.ultimo] = nuevoElem;
            hacerSubir(this.ultimo);
            exito = true;
        }
        return exito;
    }
    
    // Sube el elemento donde corresponde, si esta bien ubicado no se mueve
    private void hacerSubir(int posHijo) {
        boolean salir = false;
        Comparable temp = this.heap[this.ultimo];
        int posPadre;
        
        while (!salir) {
            posPadre = posHijo / 2;
            // Si posPadre < 0, entonces posPadre es raiz, entonces el elemento de posHijo no puede subir mas
            if (posPadre > 0) {
                if (this.heap[posPadre].compareTo(this.heap[posHijo]) < 0) {
                    this.heap[posHijo] = this.heap[posPadre];
                    this.heap[posPadre] = temp;
                    posHijo = posPadre;
                } else {
                    salir = true;
                }
            } else { 
                salir = true;
            }
        }
    }
    
    // Elimina la cima del heapMaximo y luego verifica donde debe de ir el ultimo del heapMaximo
    public boolean eliminarCima() {
        boolean exito;
        if (this.ultimo == 0) {
            exito = false;
        } else {
            this.heap[1] = this.heap[this.ultimo];
            this.ultimo--;
            hacerBajar(1);
            exito = true;
        }
        return exito;
    }
    
    private void hacerBajar(int posPadre) {
        boolean salir = false;
        Comparable temp = this.heap[posPadre];
        int posHijo;
        
        while (!salir) {
            posHijo = posPadre * 2;
            // temp tiene al menos un hijo izq y lo considera menor
            if (posHijo <= this.ultimo) {
                // hijoMenor tiene hermano derecho
                if (posHijo < this.ultimo) {
                    if (this.heap[posHijo + 1].compareTo(this.heap[posHijo]) > 0) {
                        // El hijo derecho es el menor de los dos
                        posHijo++;
                    }
                }
                // Compara al hijo menor con el padre
                if (this.heap[posHijo].compareTo(temp) > 0) {
                    this.heap[posPadre] = this.heap[posHijo];
                    this.heap[posHijo] = temp;
                    posPadre = posHijo;
                } else {
                    salir = true;
                }
            } else {
                salir = true;
            }
        }
    }
    
    // Devuelve el elemento de la cima
    public Object recuperarCima() {
        Object cima = null;
        if (this.ultimo != 0) {
            cima = this.heap[1];
        }
        return cima;
    }
    
    // Genera un String con los elementos del heap minimo
    @Override
    public String toString() {
        String cadena = "[";
        if (this.ultimo != 0) {
            for (int i = 1; i <= this.ultimo; i++) {
                cadena += this.heap[i].toString();
                if (i < this.ultimo) {
                    cadena += ", ";
                } else {
                    cadena += "]";
                }
            }
        }
        return cadena;
    }
}
