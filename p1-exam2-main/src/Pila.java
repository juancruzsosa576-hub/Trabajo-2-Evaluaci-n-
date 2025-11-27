public class Pila<T> {
    private Nodo<T> tope;

    public Pila() {
        tope = null;
    }

    public void apilar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSiguiente(tope);
        tope = nuevo;
    }

    public T desapilar() {
        if (tope == null) return null;

        T dato = tope.getDato();
        tope = tope.getSiguiente();
        return dato;
    }

    public T verTope() {
        if (tope == null) return null;
        return tope.getDato();
    }

    public boolean estaVacia() {
        return tope == null;
    }
}
