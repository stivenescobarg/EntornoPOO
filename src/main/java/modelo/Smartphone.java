package modelo;


public class Smartphone {

    private String marca;
    private String modelo;
    private int almacenamientoGB;
    private int ramGB;
    private double precio;
    private boolean encendido;
    
   
    public Smartphone() {
        this.marca = "Genérica";
        this.modelo = "Base";
        this.almacenamientoGB = 64;
        this.ramGB = 4;
        this.precio = 299.99;
        this.encendido = false;
    }
    

    public Smartphone(String marca, String modelo, int almacenamientoGB, 
                     int ramGB, double precio, boolean encendido) {
        setMarca(marca);
        setModelo(modelo);
        setAlmacenamientoGB(almacenamientoGB);
        setRamGB(ramGB);
        setPrecio(precio);
        setEncendido(encendido);
    }
    
   
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        if (marca != null && !marca.trim().isEmpty()) {
            this.marca = marca.trim();
        } else {
            throw new IllegalArgumentException("La marca no puede estar vacía");
        }
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo.trim();
        } else {
            throw new IllegalArgumentException("El modelo no puede estar vacío");
        }
    }
    
    public int getAlmacenamientoGB() {
        return almacenamientoGB;
    }
    
    public void setAlmacenamientoGB(int almacenamientoGB) {
        if (almacenamientoGB >= 16 && almacenamientoGB <= 1024) {
            this.almacenamientoGB = almacenamientoGB;
        } else {
            throw new IllegalArgumentException("El almacenamiento debe estar entre 16GB y 1024GB");
        }
    }
    
    public int getRamGB() {
        return ramGB;
    }
    
    public void setRamGB(int ramGB) {
        if (ramGB >= 2 && ramGB <= 32) {
            this.ramGB = ramGB;
        } else {
            throw new IllegalArgumentException("La RAM debe estar entre 2GB y 32GB");
        }
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        if (precio > 0 && precio <= 5000) {
            this.precio = precio;
        } else {
            throw new IllegalArgumentException("El precio debe estar entre $1 y $5000");
        }
    }
    
    public boolean isEncendido() {
        return encendido;
    }
    
    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }
    
    // Método toString
    @Override
    public String toString() {
        return String.format(
            "Smartphone [Marca=%s, Modelo=%s, Almacenamiento=%dGB, RAM=%dGB, Precio=$%.2f, Encendido=%s]",
            marca, modelo, almacenamientoGB, ramGB, precio, encendido ? "Sí" : "No"
        );
    }
}