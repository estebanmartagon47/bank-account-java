package practicaED;

/**
 * Clase que representa una cuenta bancaria.
 */
public class Cuenta {
    private int numeroCuenta;
    private double saldo;
    private Cliente cliente;

    public Cuenta(int numeroCuenta, double saldoInicial, Cliente cliente) {
        this.setNumeroCuenta(numeroCuenta);
        this.saldo = saldoInicial;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta.
     */
    public void ingresar(double cantidad) {
        saldo += cantidad;
    }

    /**
     * Retira una cantidad de dinero de la cuenta.
     */
    public void retirar(double cantidad) {
        saldo -= cantidad;
    }

    /**
     * Transfiere dinero a otra cuenta.
     */
    public void transferir(Cuenta destino, double cantidad) {
        this.retirar(cantidad);
        destino.ingresar(cantidad);
    }

    /**
     * Muestra el saldo de la cuenta.
     */
    public void mostrarSaldo() {
        System.out.println("La cuenta de " + cliente.getNombre() + " tiene " + saldo + " euros.");
    }

	public int getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(int numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}
}