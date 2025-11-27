public class Main {
    public static void main(String[] args) {

        Biblioteca lib = new Biblioteca("Central");

        Libro a = new Libro("El Principito", "111", "Saint-Exupéry", 1943);
        Libro b = new Libro("1984", "222", "Orwell", 1949);

        lib.agregarLibro(a);
        lib.agregarLibro(b);

        System.out.println("Prestando 1984...");
        lib.prestarLibro("222");

        System.out.println("Último préstamo deshecho: " + lib.deshacerUltimoPrestamo());

        System.out.println("\nLibros disponibles:");
        ListaEnlazada<Libro> disp = lib.obtenerDisponibles();
        for (int i = 0; i < disp.tamaño(); i++) {
            System.out.println(disp.obtener(i));
        }
    }
}
