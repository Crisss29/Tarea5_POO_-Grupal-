/**
 * Clase base que define la estructura general de una cuenta.
 */
class CuentaBancaria {
    protected String numeroCuenta;
    protected String titular;
    protected double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public double calcularInteresMensual() {
        return 0.0;
    }
}

/**
 * Clase CuentaInversion que implementa la logica de intereses segun el saldo.
 * Se guarda como CuentaInversion.java porque esta es la clase publica.
 */
public class CuentaInversion extends CuentaBancaria {

    public CuentaInversion(String numeroCuenta, String titular, double saldo) {
        super(numeroCuenta, titular, saldo);
    }

    @Override
    public double calcularInteresMensual() {
        double tasa;

        if (this.saldo < 1000) {
            tasa = 0.04;
        } else if (this.saldo <= 5000) {
            tasa = 0.05;
        } else {
            tasa = 0.06;
        }

        return (this.saldo * tasa) / 12;
    }

    // Metodo para probar el codigo directamente
    public static void main(String[] args) {
        CuentaInversion miCuenta = new CuentaInversion("CUENTA-001", "Alexander", 3500.0);
        
        System.out.println("--- Detalles de la Cuenta de Inversion ---");
        System.out.println("Titular: " + miCuenta.titular);
        System.out.println("Numero de Cuenta: " + miCuenta.numeroCuenta);
        System.out.println("Saldo Actual: $" + miCuenta.saldo);
        
        double interes = miCuenta.calcularInteresMensual();
        System.out.printf("Interes Mensual Calculado: $%.2f%n", interes);
    }
}
