public class ContaPoupanca extends Conta {

    public ContaPoupanca(String numero, String agencia, double saldoInicial) {
        super(numero, agencia, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado na Conta Poupança. Novo saldo: R$" + String.format("%.2f", this.saldo));
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido na Conta Poupança.");
        }
    }
}
