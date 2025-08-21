package conjuntistas;

import lineales.dinamicas.Lista;

public class ArbolBB {
    
    // Atributo de ABB
    private NodoABB raiz;
    
    // Constructor de ABB
    public ArbolBB() {
        this.raiz = null;
    }
    
    /** Operaciones basicas del TDA ArbolBB
     * @param elem
     * @return  **/
    
    /* Recibe un elemento y lo agrega en el arbol de manera ordenada. Si el elemento
       ya se encuentra en el arbol no se realiza la insercion. */
    public boolean insertar(Comparable elem) {
        boolean exito = true;
        if (this.raiz == null) {
            this.raiz = new NodoABB(elem);
        } else {
            exito = insertarAux(this.raiz, elem);
        }
        return exito;
    }
    
    // Metodo privado que verifica en donde insertar el nuevo nodo en el arbol
    private boolean insertarAux(NodoABB nodo, Comparable elem) {
        boolean exito = true;
        
        // Reporta error por elemento repetido
        if ((elem.compareTo(nodo.getElem()) == 0)) {
            exito = false;
        
        } else if (elem.compareTo(nodo.getElem()) < 0) {
            // elem es menor que el elemento del nodo: nodo.getElem()
            // Si tiene HI baja a la izquierda, sino agrega el elemento
            if (nodo.getIzquierdo() != null) {
                exito = insertarAux(nodo.getIzquierdo(), elem);
            } else {
                nodo.setIzquierdo(new NodoABB(elem));
            }
        } else { // elem es mayor que el elemento del nodo: nodo.getElem()
            // Si tiene HD baja a la derecha, sino agrega el elemento
            if (nodo.getDerecho() != null) {
                exito = insertarAux(nodo.getDerecho(),elem);
            } else {
                nodo.setDerecho(new NodoABB(elem));
            }
        }
        return exito;
    }
    
    // Verifica si el nodo pertenece en el arbol
    public boolean pertenece(Comparable elem) {
        boolean exito = true;
        if (this.raiz != null) {
            exito = perteneceAux(this.raiz,elem);
        }
        return exito;
    }
    
    // Metodo privado que verifica si el nodo se encuentra en el arbol
    private boolean perteneceAux(NodoABB nodo, Comparable elem) {
        boolean exito = false;
        
        // Si encuentra el elemento devuelve true
        if (elem.compareTo(nodo.getElem()) == 0) {
            exito = true;
        
        } else if (elem.compareTo(nodo.getElem()) < 0) {
            // elem es menor que el elemento del nodo
            // Si tiene HI sigue buscando 
            if (nodo.getIzquierdo() != null) {
                exito = perteneceAux(nodo.getIzquierdo(),elem);
            }
        } else { // elem es mayor que el elemento del nodo
            // Si tiene HD sigue buscando
            if (nodo.getDerecho() != null) {
                exito = perteneceAux(nodo.getDerecho(),elem);
            }
        }
        return exito;
    }
    
    /* Recibe el elemento que se desea eliminar y se procede a removerlo del arbol.
       Si no se encuentra el elemento no se puede realizar la eliminacion. */
    public boolean eliminar(Comparable elem) {
        return eliminarAux(this.raiz,this.raiz,elem);
    }
    
    //
    private boolean eliminarAux(NodoABB padre, NodoABB hijo, Comparable elem) {
        boolean exito = false;
        if (hijo != null) {
            
            // El elemento es menor al nodo padre, entonces baja por izquierda
            if (elem.compareTo(hijo.getElem()) < 0 ) {
                exito = eliminarAux(hijo,hijo.getIzquierdo(),elem);
                
                // El elemento es mayor al nodo padre, entonces baja por derecha
            } else if (elem.compareTo(hijo.getElem()) > 0) {
                exito = eliminarAux(hijo,hijo.getDerecho(), elem);
                
            } else { // Nodo encontrado
                exito = true;
                // Caso 1: eliminar una hoja
                if (hijo.getIzquierdo() == null && hijo.getDerecho() == null) {
                    eliminarHoja(padre,hijo);
                    // Caso 2: eliminar con 1 hijo
                } else if (hijo.getIzquierdo() == null || hijo.getDerecho() == null) {
                    eliminarConUnHijo(padre,hijo);
                } else {
                    eliminarConDosHijos(padre,hijo);
                }
            }
        }
        return exito;
    }
    
    private void eliminarHoja(NodoABB padre, NodoABB hijo) {
        if (padre != null) {
            // Caso especial: cuando el hijo es la raiz
            if (hijo == this.raiz) {
                this.raiz = null;
            }
            // Caso general
            if (padre.getIzquierdo() == hijo) {
                padre.setIzquierdo(null);
            } else if (padre.getDerecho() == hijo) {
                padre.setDerecho(null);
            }
        }
    }
    
    private void eliminarConUnHijo(NodoABB padre, NodoABB hijo) {
        if (padre != null) {
            // Caso especial: cuando el nodo a eliminar es la raiz y tiene un hijo
            if (padre == this.raiz) {
                if (padre.getIzquierdo() == hijo) {
                    this.raiz = this.raiz.getIzquierdo();
                } else if (padre.getDerecho() == hijo) {
                    this.raiz = this.raiz.getDerecho();
                }
            }
            // Caso general
            if (padre.getIzquierdo() == hijo) {
                if (hijo.getIzquierdo() != null) {
                    padre.setIzquierdo(padre.getIzquierdo().getIzquierdo());
                } else if (hijo.getDerecho() != null) {
                    padre.setDerecho(padre.getIzquierdo().getDerecho());
                }
            } else if (padre.getDerecho() == hijo) {
                if (hijo.getIzquierdo() != null) {
                    padre.setDerecho(padre.getDerecho().getIzquierdo());
                } else if (hijo.getDerecho() != null) {
                    padre.setDerecho(padre.getDerecho().getDerecho());
                }
            }
        }
    }
    
    private void eliminarConDosHijos(NodoABB padre, NodoABB hijo) {
        if (padre != null) {
            NodoABB minimo;
            
            // Caso especial: Cuando el nodo a eliminar es la raiz
            if (hijo == this.raiz) {
                minimo = buscarMinimo(this.raiz.getDerecho());
                this.raiz.setElem(minimo.getElem());
                eliminarAux(this.raiz,this.raiz.getDerecho(),minimo.getElem());
            }
            // Caso general
            if (padre.getIzquierdo() == hijo) {
                minimo = buscarMinimo(hijo.getDerecho());
                hijo.setElem(minimo.getElem());
                eliminarAux(hijo,hijo.getDerecho(),minimo.getElem());
            } else if (padre.getDerecho() == hijo) {
                minimo = buscarMinimo(hijo.getDerecho());
                hijo.setElem(minimo.getElem());
                eliminarAux(hijo, hijo.getDerecho(), minimo.getElem());
            }
        }
    }
    
    // Este metodo busca el sucesor del nodo en inorden
    private NodoABB buscarMinimo(NodoABB nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }
    
    // Devuelve un String con la estructura del ABB
    @Override
    public String toString() {
        String cadena = "";
        if (this.raiz == null) {
            cadena = "ABB Vacio!";
        } else {
            cadena = toStringAux(this.raiz);
        }
        return cadena;
    }
    
    private String toStringAux(NodoABB nodo) {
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
    
    // Devuelve una lista ordenada (inorden) del arbol
    public Lista listar() {
        Lista lista = new Lista();
        listarAux(this.raiz,lista);
        return lista;
    }
    
    private void listarAux(NodoABB nodo, Lista lista) {
        if (nodo != null) {
            listarAux(nodo.getIzquierdo(),lista);
            lista.insertar(nodo.getElem(), lista.longitud()+1);
            listarAux(nodo.getDerecho(),lista);
        }
    }
    
    /* Recorre parte del arbol y devuelve una lista ordenada con los elementos que 
       se encuentran en el intervalo [elemMinimo, elemMaximo]. */
    public Lista listarRango(Comparable elemMinimo, Comparable elemMaximo) {
        Lista lista = new Lista();
        listarRangoAux(this.raiz,elemMinimo,elemMaximo,lista);
        return lista;
    }
    
    private void listarRangoAux(NodoABB nodo, Comparable elemMinimo, Comparable elemMaximo, Lista lista) {
        if (nodo != null) {
            if (elemMinimo.compareTo(nodo.getElem()) < 0) {
                listarRangoAux(nodo.getIzquierdo(),elemMinimo,elemMaximo,lista);
            }
            
            if (elemMinimo.compareTo(nodo.getElem()) <= 0 && elemMaximo.compareTo(nodo.getElem()) >= 0) {
                lista.insertar(nodo.getElem(),lista.longitud()+1);
            }
            
            if (elemMaximo.compareTo(nodo.getElem()) > 0) {
                listarRangoAux(nodo.getDerecho(),elemMinimo,elemMaximo,lista);
            }
        }
    }
    
    // Devuelve el elemento mas pequeño del arbol
    public Comparable minimoElem() {
        return minimoElemAux(this.raiz);
    }
    
    private Comparable minimoElemAux(NodoABB nodo) {
        Comparable elem = null;
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        elem = nodo.getElem();
        return elem;
    }
    
    // Devuelve el mayor elemento del arbol
    public Comparable maximoElem() {
        return maximoElemAux(this.raiz);
    }
    
    private Comparable maximoElemAux(NodoABB nodo) {
        Comparable elem = null;
        while (nodo.getDerecho() != null) {
            nodo = nodo.getDerecho();
        }
        elem = nodo.getElem();
        return elem;
    } 
    
    
    ////////////////// EJERCICIOS SIMULACRO 2° PARCIAL ////////////////////////
    
    public void eliminarMinimo() {
        eliminarMinimoAux(this.raiz,this.raiz.getIzquierdo());
    }
    
    private void eliminarMinimoAux(NodoABB padre, NodoABB hijo) {
        while (hijo.getIzquierdo() != null) {
            padre = hijo;
            hijo = hijo.getIzquierdo();
        }
        padre.setIzquierdo(null);
        
    }
    
    public ArbolBB clonarParteInvertida(Comparable elem) {
        ArbolBB nuevo = new ArbolBB();
        nuevo.raiz = buscarRaizParteInvertida(this.raiz,elem);
        return nuevo;
    }
    
    private NodoABB buscarRaizParteInvertida(NodoABB nodoThis, Comparable elem) {
        NodoABB raiz = null;
        if (nodoThis != null) {
            if (elem.compareTo(nodoThis.getElem()) < 0) {
                raiz = buscarRaizParteInvertida(nodoThis.getIzquierdo(),elem);
            } else if (elem.compareTo(nodoThis.getElem()) > 0) {
                raiz = buscarRaizParteInvertida(nodoThis.getDerecho(),elem);
            } else { 
                // elem encontrado
                raiz = new NodoABB(nodoThis.getElem(),clonarParteInvertidaAux(nodoThis.getDerecho()),clonarParteInvertidaAux(nodoThis.getIzquierdo()));
            }
        }
        return raiz;
    }
    
    private NodoABB clonarParteInvertidaAux(NodoABB nodo) {
        NodoABB nuevo = null;
        if (nodo != null) {
            nuevo = new NodoABB(nodo.getElem(),clonarParteInvertidaAux(nodo.getDerecho()),clonarParteInvertidaAux(nodo.getIzquierdo()));
        }
        return nuevo;
    }
    
    
    ///////////////// EJERCICIOS SIMULACRO 2° PARCIAL - PARTE 2 ///////////////
    public Lista listarMayorIgual(Comparable elem) {
        Lista lista = new Lista();
        listarMayorIgualAux(this.raiz, elem, lista);
        return lista;
    }
    private void listarMayorIgualAux(NodoABB nodo, Comparable elem, Lista lista) {
        if (nodo != null) {
            if (elem.compareTo(nodo.getElem()) < 0) {
                listarMayorIgualAux(nodo.getIzquierdo(),elem,lista);
            } else if (elem.compareTo(nodo.getElem()) > 0) {
                listarMayorIgualAux(nodo.getDerecho(),elem,lista);
            }
            if (nodo.getElem().compareTo(elem) >= 0) {
                lista.insertar(nodo.getElem(), lista.longitud()+1);
                listarMayorIgualAux(nodo.getDerecho(),elem,lista);
            }
        }    
    }
    
    public Lista listarMayoresQue(Comparable valor, Comparable elem) {
        Lista lista = new Lista();
        NodoABB raizElem = buscarElem(this.raiz,elem);
        if (raizElem != null) {
            listarMayoresQueAux(raizElem,valor,lista);
        }
        return lista;
    }
    
    private NodoABB buscarElem(NodoABB nodo, Comparable elem) {
        NodoABB nuevo = null;
        if (nodo != null) {
            if (elem.compareTo(nodo.getElem()) < 0) {
                nuevo = buscarElem(nodo.getIzquierdo(),elem);
            } else if (elem.compareTo(nodo.getElem()) > 0) {
                nuevo = buscarElem(nodo.getDerecho(),elem);
            } else {
                nuevo = nodo;
            }
        }
        return nuevo;
    }
    
    private void listarMayoresQueAux(NodoABB nodo, Comparable valor, Lista lista) {
        if (nodo != null) {
            if (valor.compareTo(nodo.getElem()) < 0) {
                listarMayoresQueAux(nodo.getIzquierdo(),valor,lista);
            }
            if (nodo.getElem().compareTo(valor) > 0) {
                lista.insertar(nodo.getElem(), lista.longitud()+1);
            }
            listarMayoresQueAux(nodo.getDerecho(),valor,lista);
        }
    }
    
    public Lista listarMenores(Comparable elem) {
        Lista lista = new Lista();
        listarMenoresAux(this.raiz,elem,lista);
        return lista;
    }
    private void listarMenoresAux(NodoABB nodo, Comparable elem, Lista lista) {
        if (nodo != null) {
            listarMenoresAux(nodo.getIzquierdo(),elem,lista);
            if (nodo.getElem().compareTo(elem) < 0) {
                lista.insertar(nodo.getElem(), lista.longitud()+1);
            }
            if (elem.compareTo(nodo.getElem()) > 0) {
                listarMenoresAux(nodo.getDerecho(),elem,lista);
            }
        }
    }
}

