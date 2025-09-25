import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 
import java.util.ArrayList; 
import java.util.List; 

/**
 * Representa las ventas de boletos realizadas en un día específico.
 * Permite registrar boletos vendidos y calcular el total de la venta.
 * 
 * @author Chavarría, L.
 */
public class VentaDelDia { 
    /** Fecha de la venta */
    private String fechaDeLaVenta; 
    /** Lista de boletos vendidos en el día */
    private List<BoletoMuseo> boletosVendidos; 

    /**
     * Constructor de VentaDelDia.
     * Inicializa la fecha y la lista de boletos vendidos.
     */
    public VentaDelDia() { 
        fechaDeLaVenta = establecerFechaDeLaVenta(); 
        boletosVendidos = new ArrayList<>(); 
    } 

    /**
     * Registra un boleto vendido en la lista.
     * @param boleto Boleto a registrar
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) { 
        boletosVendidos.add(boleto); 
    } 

    /**
     * Calcula el total de la venta del día.
     * @return Suma de precios de todos los boletos vendidos
     */
    public double calcularTotalVentaDelDia() { 
        double total = 0.0; 
        for (BoletoMuseo b : boletosVendidos) { 
            total += b.getPrecio(); 
        } 
        return total; 
    } 

    /**
     * Establece la fecha de la venta como la actual.
     * @return Fecha en formato yyyy-MM-dd
     */
    private String establecerFechaDeLaVenta() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    } 

    /**
     * Representación textual de la venta del día.
     * @return Cadena con fecha, boletos y total de la venta
     */
    public String toString() { 
        String msg = "VentaDelDia\n"; 
        msg += "  Fecha: " + fechaDeLaVenta + "\n"; 
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n"; 
        msg += "  Detalle:\n"; 
        for (BoletoMuseo b : boletosVendidos) { 
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; 
        } 
        msg += "  Total: " + calcularTotalVentaDelDia(); 
        return msg; 
    } 
}
