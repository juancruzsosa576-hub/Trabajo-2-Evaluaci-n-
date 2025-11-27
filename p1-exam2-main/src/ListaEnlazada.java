public class ListaEnlazada<T> {
    private Nodo<T> cabeza;
    private int tamaño;

    public ListaEnlazada() {
        cabeza = null;
        tamaño = 0;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
        tamaño++;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= tamaño) return null;

        Nodo<T> aux = cabeza;
        int i = 0;

        while (i < indice) {
            aux = aux.getSiguiente();
            i++;
        }

        return aux.getDato();
    }

    public boolean eliminar(T dato) {
        if (cabeza == null) return false;

        if (cabeza.getDato().equals(dato)) {
            cabeza = cabeza.getSiguiente();
            tamaño--;
            return true;
        }

        Nodo<T> aux = cabeza;

        while (aux.getSiguiente() != null) {
            if (aux.getSiguiente().getDato().equals(dato)) {
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
                tamaño--;
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public boolean contiene(T dato) {
        Nodo<T> aux = cabeza;

        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }

    public void limpiar() {
        cabeza = null;
        tamaño = 0;
    }

    public int tamaño() {
        return tamaño;
    }
}
