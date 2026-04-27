class CuentaAhorros extends CuentaBancaria {

    public CuentaAhorros(String numeroCuenta, String titular, double saldo) {
        super(numeroCuenta, titular, saldo);
    }

    @Override
    public double calcularInteresMensual() {
        return (saldo * 0.03) / 12;
    }
}
