package practicaED;

/**
 * Programa de prueba del Banco Java.
 */
public class TestBanco {
    public static void main(String[] args) {

        // Crear clientes
        Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
        Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez", "Calle Sol, 4");

        // Crear cuentas con saldo inicial de 100€
        Cuenta cuentaAntonio = new Cuenta(48151, 100, antonio);
        Cuenta cuentaBeatriz = new Cuenta(62342, 100, beatriz);

        // Consultar saldo inicial
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();

        // Beatriz transfiere 50€ a Antonio
        cuentaBeatriz.transferir(cuentaAntonio, 50);

        // Consultar saldo tras transferencia
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();

        // Antonio gana 100€ en una rifa
        cuentaAntonio.ingresar(100);

        // Beatriz paga 30€ a Hacienda
        cuentaBeatriz.retirar(30);

        // Consultar saldo tras ingresos y retiros
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();

        // Antonio devuelve 50€ a Beatriz
        cuentaAntonio.transferir(cuentaBeatriz, 50);

        // Consultar saldo final
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();
     // Commit temporal para cerrar issues #2 y #3
    }
}