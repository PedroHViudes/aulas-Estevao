public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(String numero, String agencia, double saldoInicial) {
        super(numero, agencia, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado na Conta Corrente. Novo saldo: R$" + String.format("%.2f", this.saldo));
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido na Conta Corrente.");
        }
    }

    @Override
    public double calcularTributo() {
        return this.saldo * 0.01; 
    }
}
