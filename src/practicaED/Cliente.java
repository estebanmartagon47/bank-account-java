package practicaED;

/**
 * Representa un cliente del banco.
 */
public class Cliente {
    private String dni;
    private String nombre;
    private String direccion;

    /**
     * Constructor de Cliente.
     * @param dni DNI del cliente
     * @param nombre Nombre del cliente
     * @param direccion Dirección del cliente
     */
    public Cliente(String dni, String nombre, String direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }
}