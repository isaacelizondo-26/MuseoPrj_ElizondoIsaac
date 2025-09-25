/**
 * Representa una persona que puede visitar el museo
 * y tener asignado un boleto.
 * 
 * @author Chavarría, L.
 */
public class Persona { 
    /** Nombre de la persona */
    private String nombre; 
    /** Identificación de la persona */
    private String identificacion; 
    /** Boleto asignado a la persona */
    private BoletoMuseo miBoleto;  

    /**
     * Constructor de Persona con nombre e identificación.
     * @param nombre Nombre de la persona
     * @param ident Identificación de la persona
     */
    public Persona(String nombre, String ident) { 
        this(nombre); 
        identificacion = ident;
    } 

    /**
     * Constructor de Persona con solo nombre.
     * @param nombre Nombre de la persona
     */
    public Persona(String nombre) { 
        this.nombre = nombre; 
    } 

    /**
     * Asigna la identificación de la persona.
     * @param pIdentificacion Identificación a asignar
     */
    public void setIdentificacion(String pIdentificacion) { 
        identificacion = pIdentificacion; 
    } 

    /**
     * Asigna un boleto a la persona.
     * @param pMiBoleto Boleto a asignar
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) { 
        miBoleto = pMiBoleto; 
    } 

    /**
     * Consulta el número de boleto asignado a la persona.
     * @return Número del boleto
     */
    public int consultarMiNumeroDeBoleto() { 
        return miBoleto.getNumeroBoleto(); 
    } 

    /**
     * Representación textual de la persona.
     * @return Cadena con nombre, identificación y boleto asignado
     */
    public String toString() { 
        String msg = "Persona\n"; 
        msg += "  Nombre: " + nombre + "\n"; 
        msg += "  Identificacion: " + identificacion + "\n"; 
        if (miBoleto != null) { 
            msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n"; 
        } else { 
            msg += "  Boleto asignado: (ninguno)\n"; 
        } 
        return msg; 
    } 
}
