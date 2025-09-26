public abstract class Conta {
    protected String numero;
    protected String agencia;
    protected double saldo;

    public Conta(String numero, String agencia, double saldoInicial) {
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldoInicial;
    }

    public abstract void sacar(double valor);

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado. Novo saldo: R$" + String.format("%.2f", this.saldo));
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }

    public String getAgencia() {
        return agencia;
    }
}
