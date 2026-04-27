class CuentaCorriente extends CuentaBancaria {

    public CuentaCorriente(String numeroCuenta, String titular, double saldo) {
        super(numeroCuenta, titular, saldo);
    }

    @Override
    public void retirar(double monto) {
        if (monto > 0 && saldo - monto >= -500) {
            saldo -= monto;
        } else {
            System.out.println(" Sobregiro no permitido");
        }
    }

    @Override
    public double calcularInteresMensual() {
        return 0; // no genera interés
    }
}
