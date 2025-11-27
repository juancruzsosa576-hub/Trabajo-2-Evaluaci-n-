public class Libro {
    private String titulo;
    private String isbn;
    private String autor;
    private int añoPublicacion;
    private boolean disponible;
    private int vecesPrestado;

    public Libro(String titulo, String isbn, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        this.disponible = true;
        this.vecesPrestado = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public int getVecesPrestado() {
        return vecesPrestado;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAñoPublicacion(int año) {
        this.añoPublicacion = año;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void setVecesPrestado(int vecesPrestado) {
        this.vecesPrestado = vecesPrestado;
    }

    public boolean prestar() {
        if (disponible) {
            disponible = false;
            vecesPrestado++;
            return true;
        }
        return false;
    }

    public void devolver() {
        disponible = true;
    }

    @Override
    public String toString() {
        return titulo + " | " + autor + " | " + isbn + " | " + añoPublicacion +
               " | Disponible: " + disponible + " | Prestado: " + vecesPrestado + " veces";
    }
}
