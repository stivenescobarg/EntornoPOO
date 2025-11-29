package modelo;

public class LibroTexto {
    // Atributos privados
    private String titulo;
    private String autor;
    private String isbn;
    private int edicion;
    private double precio;
    private boolean digital;

    public LibroTexto() {
        this.titulo = "Título por defecto";
        this.autor = "Autor desconocido";
        this.isbn = "000-0-00-000000-0";
        this.edicion = 1;
        this.precio = 49.99;
        this.digital = false;
    }
    

    public LibroTexto(String titulo, String autor, String isbn, 
                     int edicion, double precio, boolean digital) {
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);
        setEdicion(edicion);
        setPrecio(precio);
        setDigital(digital);
    }
    
   
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo.trim();
        } else {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
        if (autor != null && !autor.trim().isEmpty()) {
            this.autor = autor.trim();
        } else {
            throw new IllegalArgumentException("El autor no puede estar vacío");
        }
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        if (isbn != null && isbn.matches("\\d{3}-\\d-\\d{2}-\\d{6}-\\d")) {
            this.isbn = isbn;
        } else {
            throw new IllegalArgumentException("ISBN debe tener formato XXX-X-XX-XXXXXX-X");
        }
    }
    
    public int getEdicion() {
        return edicion;
    }
    
    public void setEdicion(int edicion) {
        if (edicion >= 1 && edicion <= 20) {
            this.edicion = edicion;
        } else {
            throw new IllegalArgumentException("La edición debe estar entre 1 y 20");
        }
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        if (precio > 0 && precio <= 500) {
            this.precio = precio;
        } else {
            throw new IllegalArgumentException("El precio debe estar entre $1 y $500");
        }
    }
    
    public boolean isDigital() {
        return digital;
    }
    
    public void setDigital(boolean digital) {
        this.digital = digital;
    }
    
   
    @Override
    public String toString() {
        return String.format(
            "LibroTexto [Título=%s, Autor=%s, ISBN=%s, Edición=%d, Precio=$%.2f, Digital=%s]",
            titulo, autor, isbn, edicion, precio, digital ? "Sí" : "No"
        );
    }
}