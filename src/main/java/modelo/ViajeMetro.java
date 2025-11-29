package modelo;

/**
 * Clase que representa un viaje en metro del transporte urbano
 */
public class ViajeMetro {
    // Atributos privados
    private String linea;
    private String estacionOrigen;
    private String estacionDestino;
    private double precio;
    private boolean valido;
    private int tiempoViaje;
    
 
    public ViajeMetro() {
        this.linea = "A";
        this.estacionOrigen = "Bello";
        this.estacionDestino = "Hospital";
        this.precio = 1420.0;
        this.valido = true;
        this.tiempoViaje = 25; 
    }
    
   
    public ViajeMetro(String linea, String estacionOrigen, String estacionDestino, 
                      double precio, boolean valido, int tiempoViaje) {
        setLinea(linea);
        setEstacionOrigen(estacionOrigen);
        setEstacionDestino(estacionDestino);
        setPrecio(precio);
        setValido(valido);
        settiempoViaje(tiempoViaje);
    }
    

    public String getLinea() {
        return linea;
    }
    
    public void setLinea(String linea) {
        if (linea != null && linea.matches("L[1-9]\\d?")) {
            this.linea = linea;
        } else {
            throw new IllegalArgumentException("La línea debe tener formato, A, B, L1, L2, etc.");
        }
    }
    
    public String getEstacionOrigen() {
        return estacionOrigen;
    }
    
    public void setEstacionOrigen(String estacionOrigen) {
        if (estacionOrigen != null && !estacionOrigen.trim().isEmpty()) {
            this.estacionOrigen = estacionOrigen.trim();
        } else {
            throw new IllegalArgumentException("La estación de origen no puede estar vacía");
        }
    }
    
    public String getEstacionDestino() {
        return estacionDestino;
    }
    
    public void setEstacionDestino(String estacionDestino) {
        if (estacionDestino != null && !estacionDestino.trim().isEmpty()) {
            this.estacionDestino = estacionDestino.trim();
        } else {
            throw new IllegalArgumentException("La estación de destino no puede estar vacía");
        }
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        if (precio >= 1420 && precio <= 3900) {
            this.precio = precio;
        } else {
            throw new IllegalArgumentException("El precio debe estar entre $1420 y $3900");
        }
    }
    
    public boolean isValido() {
        return valido;
    }
    
    public void setValido(boolean valido) {
        this.valido = valido;
    }
    
    public int gettiempoViaje() {
        return tiempoViaje;
    }
    
    public void settiempoViaje(int tiempoViaje) {
        if (tiempoViaje >= 0 && tiempoViaje <= 90) {
            this.tiempoViaje = tiempoViaje;
        } else {
            throw new IllegalArgumentException("Los minutos debe estar entre 0 y 90");
        }
    }
    
    @Override
    public String toString() {
        return String.format(
            "ViajeMetro [Línea=%s, Origen=%s, Destino=%s, Precio=$%,.0f, Válido=%s, Minutos=%d:00]",
            linea, estacionOrigen, estacionDestino, precio, valido ? "Sí" : "No", tiempoViaje
        );
    }
}