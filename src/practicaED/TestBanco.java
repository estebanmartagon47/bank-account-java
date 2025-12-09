package practicaED;

public class TestBanco {
    public static void main(String[] args) {
        // Crear clientes
        Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
        Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez", "Calle Sol, 4");

        // Crear cuentas con saldo inicial de 100€
        Cuenta cuentaAntonio = new Cuenta(48151, 100, antonio);
        Cuenta cuentaBeatriz = new Cuenta(62342, 100, beatriz);

        // Mostrar saldos iniciales
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();

        // Beatriz transfiere 50€ a Antonio
        cuentaBeatriz.transferir(cuentaAntonio, 50);

        // Mostrar saldos después de la transferencia
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();

        // Antonio gana 100€ y Beatriz paga 30€ a Hacienda
        cuentaAntonio.ingresar(100);
        cuentaBeatriz.retirar(30);

        // Mostrar saldos
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();

        // Antonio devuelve los 50€ a Beatriz
        cuentaAntonio.transferir(cuentaBeatriz, 50);

        // Mostrar saldos finales
        cuentaAntonio.mostrarSaldo();
        cuentaBeatriz.mostrarSaldo();
    }
}