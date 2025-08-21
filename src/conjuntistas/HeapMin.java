package conjuntistas;

public class HeapMin {

    // Atributos de Arbol Heap
    private Comparable[] heap;
    private int ultimo;
    private static final int TAMANIO = 20;

    // Constructor de Arbol Heap
    public HeapMin() {
        this.heap = new Comparable[TAMANIO];
        this.ultimo = 0;
    }

    /* Operaciones del TDA Arbol Heap */
    
    /* Recibe un elemento y lo inserta en el heap. */
    public boolean insertar(Comparable elem) {
        boolean exito;

        if (this.ultimo >= this.TAMANIO) {
            exito = false;
        } else {
            this.ultimo++;
            this.heap[this.ultimo] = elem;
            hacerSubir(this.ultimo);
            exito = true;
        }
        return exito;
    }

    // Metodo privado 
    private void hacerSubir(int posHijo) {
        boolean salir = false;
        Comparable temp = this.heap[posHijo];
        int posPadre;
        while (!salir) {
            posPadre = posHijo / 2;
            // Verifica que posPadre no sea raiz 
            if (posPadre > 0) {                   
                // El padre es mayor al hijo, se intercambian
                if (this.heap[posPadre].compareTo(temp) > 0) {
                    this.heap[posHijo] = this.heap[posPadre];
                    this.heap[posPadre] = temp;
                    posHijo = posPadre;
                } else {
                    // El temp esta bien ubicado
                    salir = true;
                }
            } else {
                // El temp llego a la raiz
                salir = true;
            }
        }
    }
    
    public boolean eliminarCima() {
        boolean exito;
        if (this.ultimo == 0) {
            exito = false;
        } else {
            // Saca la raiz y pone la ultima hoja en su lugar
            this.heap[1] = this.heap[this.ultimo];
            this.ultimo--;
            // Reestablece la propiedad de heap minimo
            hacerBajar(1);
            exito = true;
        }
        return exito;
    }
    
    // Hace bajar el elemento a donde le corresponde
    private void hacerBajar(int posPadre) {
        int posHijo;
        Comparable temp = this.heap[posPadre];
        boolean salir = false;
        
        while (!salir) {
            posHijo = posPadre * 2;
            // temp tiene al menos un hijo izq y lo considera menor
            if (posHijo <= this.ultimo) {
                // hijoMenor tiene hermano derecho
                if (posHijo < this.ultimo) {
                    if (this.heap[posHijo + 1].compareTo(this.heap[posHijo]) < 0) {
                        // El hijo derecho es el menor de los dos
                        posHijo++;
                    }
                }
                // Compara al hijo menor con el padre
                if (this.heap[posHijo].compareTo(temp) < 0) {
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
