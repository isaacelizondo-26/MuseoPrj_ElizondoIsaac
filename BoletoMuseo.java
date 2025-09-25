import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 

/**
 * Representa un boleto emitido por el museo.
 * Incluye precio, número de boleto y fecha de emisión.
 * 
 * @author Chavarría, L.
 */
public class BoletoMuseo { 
    /** Precio del boleto */
    private double precio; 
    /** Número del boleto (único, incremental) */
    private int numeroBoleto; 
    /** Fecha en que se emitió el boleto */
    private String fechaEmision; 
    /** Contador global de boletos emitidos */
    private static int contador = 0;

    /**
     * Constructor de BoletoMuseo.
     * @param precio Precio del boleto
     */
    public BoletoMuseo(double precio) { 
        this.precio = precio; 
        contador++; 
        this.numeroBoleto = contador; 
        this.fechaEmision = establecerFechaEmisionBoleto(); 
    } 

    /**
     * Establece la fecha de emisión del boleto.
     * @return Fecha actual en formato yyyy-MM-dd
     */
    private String establecerFechaEmisionBoleto() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    } 

    /**
     * Devuelve el contador global de boletos creados.
     * @return Cantidad de boletos emitidos
     */
    public static int getContador() { 
        return contador; 
    } 

    /**
     * Devuelve el número del boleto.
     * @return Número del boleto
     */
    public int getNumeroBoleto() { 
        return numeroBoleto;  
    } 

    /**
     * Devuelve el precio del boleto.
     * @return Precio del boleto
     */
    public double getPrecio() { 
        return precio;  
    } 

    /**
     * Representación textual del boleto.
     * @return Cadena con número, precio y fecha
     */
    public String toString() { 
        String msg = "BoletoMuseo\n"; 
        msg += "  Numero: " + numeroBoleto + "\n"; 
        msg += "  Precio: " + precio + "\n"; 
        msg += "  Fecha Emision: " + fechaEmision; 
        return msg; 
    } 
}
