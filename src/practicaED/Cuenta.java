package practicaED;

/**
 * Representa una cuenta bancaria de un cliente.
 */
public class Cuenta {
    private int numeroCuenta;
    private double saldo;
    private Cliente cliente;

    /**
     * Constructor de Cuenta.
     * @param numeroCuenta Número de cuenta
     * @param saldoInicial Saldo inicial (por defecto 100€)
     * @param cliente Cliente propietario de la cuenta
     */
    public Cuenta(int numeroCuenta, double saldoInicial, Cliente cliente) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta.
     * @param cantidad Cantidad a ingresar
     */
    public void ingresar(double cantidad) {
        saldo += cantidad;
    }

    /**
     * Retira una cantidad de dinero de la cuenta.
     * @param cantidad Cantidad a retirar
     */
    public void retirar(double cantidad) {
        saldo -= cantidad;
    }

    /**
     * Transfiere una cantidad a otra cuenta.
     * @param destino Cuenta destino
     * @param cantidad Cantidad a transferir
     */
    public void transferir(Cuenta destino, double cantidad) {
        this.retirar(cantidad);
        destino.ingresar(cantidad);
    }

    /**
     * Muestra el saldo de la cuenta en consola.
     */
    public void mostrarSaldo() {
        System.out.println("La cuenta de " + cliente.getNombre() + " tiene " + saldo + " euros.");
    }
}