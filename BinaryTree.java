package implementaciones;
import interfaces.ITreeIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.EmptyStackException; // Necesario para los iteradores

/**
 * BinaryTree.java
 * * Clase concreta que extiende BinaryTreeComun e implementa los iteradores
 * y la función de búsqueda recursiva.
 * * @author mdomitsu
 */
public class BinaryTree<T> extends BinaryTreeComun<T> implements ITreeIterator<T> {
    
    // --- ITERADOR INORDEN (DADO ORIGINALMENTE) ---
    class InorderIterator implements Iterator<T>{
        private LinkedListStack<NodoArbolBinario<T>> pilaNodos;
        private NodoArbolBinario<T> nodoActual;
        
        public InorderIterator() {
            pilaNodos = new LinkedListStack<>();
            nodoActual = raiz;
            pushSubArbolIzquierdo(nodoActual);
        }
        
        private void pushSubArbolIzquierdo(NodoArbolBinario<T> nodoActual) {
            while(nodoActual != null) {
                pilaNodos.push(nodoActual);
                nodoActual = nodoActual.hijoIzq;
            }
        }
        
        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }
        
        @Override
        public T next() {
            if(!pilaNodos.empty()) {
                NodoArbolBinario<T> nodoSig = pilaNodos.pop();
                pushSubArbolIzquierdo(nodoSig.hijoDer);
                return nodoSig.dato;
            }
            else throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    // --- ITERADOR PREORDEN (AÑADIDO) ---
    class PreorderIterator implements Iterator<T>{
        private LinkedListStack<NodoArbolBinario<T>> pilaNodos;

        public PreorderIterator() {
            pilaNodos = new LinkedListStack<>();
            if (raiz != null) {
                pilaNodos.push(raiz);
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            
            NodoArbolBinario<T> nodoActual = pilaNodos.pop();
            
            if (nodoActual.hijoDer != null) {
                pilaNodos.push(nodoActual.hijoDer);
            }
            if (nodoActual.hijoIzq != null) {
                pilaNodos.push(nodoActual.hijoIzq);
            }
            
            return nodoActual.dato;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    // --- ITERADOR POSTORDEN (AÑADIDO) ---
    class PostorderIterator implements Iterator<T>{
        private LinkedListStack<NodoArbolBinario<T>> pilaFinal;
        
        public PostorderIterator() {
            LinkedListStack<NodoArbolBinario<T>> pilaAux = new LinkedListStack<>();
            pilaFinal = new LinkedListStack<>();
            
            if (raiz != null) {
                pilaAux.push(raiz);
                while (!pilaAux.empty()) {
                    NodoArbolBinario<T> nodo = pilaAux.pop();
                    pilaFinal.push(nodo);
                    
                    if (nodo.hijoIzq != null) {
                        pilaAux.push(nodo.hijoIzq);
                    }
                    if (nodo.hijoDer != null) {
                        pilaAux.push(nodo.hijoDer);
                    }
                }
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaFinal.empty();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return pilaFinal.pop().dato;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    // --- CONSTRUCTORES ---
    public BinaryTree() {
        raiz = null;
    }
    
    public BinaryTree(T datoRaiz) {
        raiz = new NodoArbolBinario(datoRaiz);
    }
    
    public BinaryTree(T datoRaiz, BinaryTree<T> arbolIzq,
            BinaryTree<T> arbolDer) {
        setTree(datoRaiz, arbolIzq, arbolDer);
    }
    
    private void setTree(T datoRaiz, BinaryTree<T> arbolIzq,
            BinaryTree<T> arbolDer) {
        raiz = new NodoArbolBinario(datoRaiz);
        if ((arbolIzq != null) && !arbolIzq.empty()) {
            raiz.hijoIzq = copy(arbolIzq.raiz);
        }
        if ((arbolDer != null) && !arbolDer.empty()) {
            raiz.hijoDer = copy(arbolDer.raiz);
        }
    }
    
    private NodoArbolBinario<T> copy(NodoArbolBinario<T> nodo) {
        NodoArbolBinario<T> nuevoNodo
        = new NodoArbolBinario<>(nodo.dato);
        if (nodo.hijoIzq != null) {
            nuevoNodo.hijoIzq = copy(nodo.hijoIzq);
        }
        if (nodo.hijoDer != null) {
            nuevoNodo.hijoDer = copy(nodo.hijoDer);
        }
        return nuevoNodo;
    }
    
    // --- IMPLEMENTACIÓN DEL PUNTO 4: BÚSQUEDA RECURSIVA ---
    
    /**
     * Busca recursivamente si un objeto dado se encuentra en algun nodo del arbol.
     * @param obj Objeto a buscar (requiere que la clase T tenga implementado equals())
     * @return true si se encuentra el objeto, false en caso contrario.
     */
    public boolean buscarRecursivo(T obj) {
        return buscarRecursivo(raiz, obj);
    }

    /**
     * Metodo recursivo auxiliar para la busqueda
     */
    private boolean buscarRecursivo(NodoArbolBinario<T> nodo, T obj) {
        // Caso base: Si el nodo es nulo, no se encontró.
        if (nodo == null) {
            return false;
        }

        // Caso de exito: Si el dato del nodo es igual al objeto buscado.
        if (nodo.dato.equals(obj)) {
            return true;
        }

        // Llamadas recursivas: Buscar en el subarbol izquierdo
        boolean encontradoIzq = buscarRecursivo(nodo.hijoIzq, obj);
        
        // Si se encontró en la izquierda, no es necesario buscar a la derecha
        if (encontradoIzq) {
            return true;
        }

        // Llamada recursiva: Buscar en el subarbol derecho
        return buscarRecursivo(nodo.hijoDer, obj);
    }
    
    // --- MÉTODOS DE ITERADOR ---
    @Override
    public Iterator<T> getInorderIterator() {
        return new InorderIterator();
    }
    
    @Override
    public Iterator<T> getPreorderIterator() {
        return new PreorderIterator();
    }
    
    @Override
    public Iterator<T> getPostorderIterator() {
        return new PostorderIterator();
    }
    
    public String toStringInOrder() {
        Iterator<T> iter = getInorderIterator();
        String s = "[";
        if(iter.hasNext()) {
            s += iter.next();
            while(iter.hasNext())
                s += ", " +iter.next();
        }
        s += "]";
        return s;
    }
}   