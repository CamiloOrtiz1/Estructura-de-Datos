package conjuntistas;

public class ArbolAVL {
    
    // Atributo de Arbol AVL
    private NodoAVL raiz;
    
    // Constructor
    public ArbolAVL() {
        this.raiz = null;
    }
    
    // Operaciones basicas del TDA Arbol AVL
    public boolean insertar(Comparable elem) {
        boolean exito = true;
        if (this.raiz == null) {
            this.raiz = new NodoAVL(elem,null,null);
            this.raiz.recalcularAltura();
        } else {
            exito = insertarAux(this.raiz,null,elem);
        }
        return exito;
    }
    
    private boolean insertarAux(NodoAVL nodo, NodoAVL nodoPadre, Comparable elem) {
        boolean exito = true;
        
        // Si el elemento es igual devuelve false, ya que no puede tener repetidos
        if (elem.compareTo(nodo.getElem()) == 0) {
            exito = false;
            
        } else if (elem.compareTo(nodo.getElem()) < 0) {
            if (nodo.getIzquierdo() == null) { // Si no hay nada se inserta
                nodo.setIzquierdo(new NodoAVL(elem,null,null));
            } else {
                exito = insertarAux(nodo.getIzquierdo(),nodo,elem); // Sigo con el subArbol izquierdo
            }
        } else if (elem.compareTo(nodo.getElem()) > 0) {
            if (nodo.getDerecho() == null) { // Si no hay nada se inserta
                nodo.setDerecho(new NodoAVL(elem,null,null));
            } else {
                exito = insertarAux(nodo.getDerecho(),nodo,elem); // Sigo con el subArbol derecho
            }
        }
        if (exito) {
            nodo.recalcularAltura();
            int balance = getBalance(nodo);
            if (balance < -1 || balance > 1) {
                balancear(nodo,nodoPadre,balance);
            }
        }
        return exito;
    }
    
    // Este metodo balancea un nodo
    private void balancear(NodoAVL nodo, NodoAVL nodoPadre, int balance) {
        if (balance == 2) {
            int balanceHijoIzq = getBalance(nodo.getIzquierdo());
            if (balanceHijoIzq >= 0) {
                if (nodoPadre == null) {
                    // Rotacion simple derecha
                    rotarDerecha(nodo);
                } else {
                    nodoPadre.setIzquierdo(rotarDerecha(nodo));
                }
            } else {
                // Rotacion doble izquierda - derecha
                if (nodoPadre == null) {
                    nodo.setIzquierdo(rotarIzquierda(nodo.getIzquierdo()));
                    rotarDerecha(nodo);
                } else {
                    nodo.setIzquierdo(rotarIzquierda(nodo.getIzquierdo()));
                    if (nodoPadre.getIzquierdo() == nodo) {
                        nodoPadre.setIzquierdo(rotarDerecha(nodo));
                    } else {
                        nodoPadre.setDerecho(rotarDerecha(nodo));
                    }
                }
            }
        } else if (balance == -2) {
            int balanceHijoDer = getBalance(nodo.getDerecho());
            if (balanceHijoDer <= 0) {
                if (nodoPadre == null) {
                    // Rotacion simple izquierda
                    rotarIzquierda(nodo);
                } else {
                    nodoPadre.setDerecho(rotarDerecha(nodo));
                }
            } else if (balanceHijoDer == 1) {
                // Rotacion doble derecha - izquierda
                if (nodoPadre == null) {
                    nodo.setDerecho(rotarDerecha(nodo.getDerecho()));
                    rotarIzquierda(nodo);
                } else {
                    nodo.setDerecho(rotarDerecha(nodo.getDerecho()));
                    if (nodoPadre.getDerecho() == nodo) {
                        nodoPadre.setDerecho(rotarIzquierda(nodo));
                    } else {
                        nodoPadre.setIzquierdo(rotarIzquierda(nodo));
                    }
                }
            }
        }
    }
    
    /*public boolean eliminar(Comparable elem) {
        boolean exito;
        
    }
    */
    
    private int getBalance(NodoAVL nodo) {
        return altura(nodo.getIzquierdo()) - altura(nodo.getDerecho());
    }
    
    private int altura(NodoAVL nodo) {
        int altura = -1;
        if (nodo != null) {
            altura = nodo.getAltura();
        }
        return altura;
    }
    
    ////////// METODOS DE ROTACIONES //////////////
    private NodoAVL rotarDerecha(NodoAVL nodo) {
        NodoAVL nuevaRaiz = nodo.getIzquierdo();
        NodoAVL temp = nuevaRaiz.getDerecho();
        if (this.raiz == nodo) {
            this.raiz = nuevaRaiz;
        }
        // Seteo enlaces
        nuevaRaiz.setDerecho(nodo);
        nodo.setIzquierdo(temp);
        // Recalculo alturas
        nuevaRaiz.recalcularAltura();
        nodo.recalcularAltura();
        return nuevaRaiz;
    }
    
    private NodoAVL rotarIzquierda(NodoAVL nodo) {
        NodoAVL nuevaRaiz = nodo.getDerecho();
        NodoAVL temp = nuevaRaiz.getIzquierdo();
        if (this.raiz == nodo) {
            this.raiz = nuevaRaiz;
        }
        // Seteo enlaces
        nuevaRaiz.setIzquierdo(nodo);
        nodo.setDerecho(temp);
        // Recalculo alturas
        nuevaRaiz.recalcularAltura();
        nodo.recalcularAltura();
        return nuevaRaiz;
    }
    
    
    // Devuelve un String con la estructura del ABB
    @Override
    public String toString() {
        String cadena = "";
        if (this.raiz == null) {
            cadena = "Arbol AVL Vacio!";
        } else {
            cadena = toStringAux(this.raiz);
        }
        return cadena;
    }
    
    private String toStringAux(NodoAVL nodo) {
        String cadena = "";
        if (nodo != null) {
            if (nodo.getIzquierdo() != null && nodo.getDerecho() != null) {
                cadena += nodo.getElem() + " --> " + " HI: " +nodo.getIzquierdo().getElem() +"  HD: " +nodo.getDerecho().getElem() +"\n";
            } else if (nodo.getIzquierdo() == null && nodo.getDerecho() != null) {
                cadena += nodo.getElem() + " --> " + " HI:-   HD: " +nodo.getDerecho().getElem() + "\n";
            } else if (nodo.getIzquierdo() != null && nodo.getDerecho() == null) {
                cadena += nodo.getElem() + " --> " + " HI: " +nodo.getIzquierdo().getElem() +"  HD:-  \n";
            } else {
                cadena += nodo.getElem() + " --> " + " HI:-   HD:-  \n";
            }
            cadena += toStringAux(nodo.getIzquierdo());
            cadena += toStringAux(nodo.getDerecho());
        }
        return cadena;
    }
}
