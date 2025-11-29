import modelo.Smartphone;
import modelo.LibroTexto;
import modelo.ViajeMetro;

/**
 * Clase principal para probar las tres clases del entorno
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DE CLASES DEL ENTORNO ===");
        System.out.println();
        
        // Probar clase Smartphone
        System.out.println("SMARTPHONES:");
        System.out.println("---------------");
        
        // Smartphone con constructor vacío
        Smartphone phone1 = new Smartphone();
        System.out.println("Phone1 (vacío): " + phone1.toString());
        
        // Smartphone con constructor parámetros
        Smartphone phone2 = new Smartphone("Samsung", "Galaxy S23", 256, 8, 899.99, true);
        System.out.println("Phone2 (paráms): " + phone2.toString());
        
        System.out.println();
        
        // Probar clase LibroTexto
        System.out.println("LIBROS DE TEXTO:");
        System.out.println("-------------------");
        
        // LibroTexto con constructor vacío
        LibroTexto libro1 = new LibroTexto();
        System.out.println("Libro1 (vacío): " + libro1.toString());
        
        // LibroTexto con constructor parámetros
        LibroTexto libro2 = new LibroTexto("Java Programming", "John Doe", "123-4-56-789012-3", 
                                          3, 89.99, false);
        System.out.println("Libro2 (paráms): " + libro2.toString());
        
        System.out.println();
        
        // Probar clase ViajeMetro
        System.out.println("VIAJES DE METRO:");
        System.out.println("--------------------");
        
        // ViajeMetro con constructor vacío
        ViajeMetro viaje1 = new ViajeMetro();
        System.out.println("Viaje1 (vacío): " + viaje1.toString());
        
        // ViajeMetro con constructor parámetros
        ViajeMetro viaje2 = new ViajeMetro("L2", "Niquía", "San Antonio", 
                                          3900.0, true, 30);
        System.out.println("Viaje2 (paráms): " + viaje2.toString());
        
        System.out.println();
        System.out.println("=== PRUEBAS DE VALIDACIÓN ===");
        
        // Probar validaciones
        try {
            Smartphone phoneInvalido = new Smartphone("", "Modelo", 64, 4, 299.99, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Validación marca vacía: " + e.getMessage());
        }
        
        try {
            LibroTexto libroInvalido = new LibroTexto("Título", "Autor", "ISBN-invalido", 
                                                     1, 49.99, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Validación ISBN: " + e.getMessage());
        }
        
        try {
            ViajeMetro viajeInvalido = new ViajeMetro("L99", "Origen", "Destino", 
                                                      3000.0, true, 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Validación línea: " + e.getMessage());
        }
        
        try {
            ViajeMetro viajeInvalido2 = new ViajeMetro("L1", "Origen", "Destino", 
                                                       1000.0, true, 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Validación precio mínimo: " + e.getMessage());
        }
    }
}