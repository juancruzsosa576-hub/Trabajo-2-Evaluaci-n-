public class Biblioteca {
    private String nombre;
    private ListaEnlazada<Libro> libros;
    private Pila<String> historialPrestamos;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        libros = new ListaEnlazada<>();
        historialPrestamos = new Pila<>();
    }

    public void agregarLibro(Libro libro) {
        libros.agregar(libro);
    }

    public boolean eliminarLibro(String isbn) {
        for (int i = 0; i < libros.tamaño(); i++) {
            Libro b = libros.obtener(i);
            if (b.getIsbn().equalsIgnoreCase(isbn)) {
                libros.eliminar(b);
                return true;
            }
        }
        return false;
    }

    public Libro buscarPorIsbn(String isbn) {
        for (int i = 0; i < libros.tamaño(); i++) {
            Libro b = libros.obtener(i);
            if (b.getIsbn().equalsIgnoreCase(isbn)) {
                return b;
            }
        }
        return null;
    }

    public ListaEnlazada<Libro> buscarPorTitulo(String titulo) {
        ListaEnlazada<Libro> resultado = new ListaEnlazada<>();
        for (int i = 0; i < libros.tamaño(); i++) {
            Libro b = libros.obtener(i);
            if (b.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.agregar(b);
            }
        }
        return resultado;
    }

    public ListaEnlazada<Libro> obtenerDisponibles() {
        ListaEnlazada<Libro> resultado = new ListaEnlazada<>();
        for (int i = 0; i < libros.tamaño(); i++) {
            Libro b = libros.obtener(i);
            if (b.estaDisponible()) resultado.agregar(b);
        }
        return resultado;
    }

    public boolean prestarLibro(String isbn) {
        Libro b = buscarPorIsbn(isbn);
        if (b == null) return false;

        if (b.prestar()) {
            historialPrestamos.apilar(isbn);
            return true;
        }
        return false;
    }

    public String deshacerUltimoPrestamo() {
        String ultimo = historialPrestamos.desapilar();
        if (ultimo == null) return null;

        Libro b = buscarPorIsbn(ultimo);
        if (b != null) b.devolver();

        return ultimo;
    }
}
