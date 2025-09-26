public class TesteContas {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("12345-6", "001", 1000.0);
        ContaPoupanca cp = new ContaPoupanca("78901-2", "001", 500.0);

        System.out.println("\n--- Testando Conta Corrente ---");
        System.out.println("Saldo inicial CC: R$" + String.format("%.2f", cc.getSaldo()));
        cc.depositar(200.0);
        cc.sacar(150.0);
        System.out.println("Saldo atual CC: R$" + String.format("%.2f", cc.getSaldo()));
        System.out.println("Tributo a pagar CC: R$" + String.format("%.2f", cc.calcularTributo()));

        System.out.println("\n--- Testando Conta Poupança ---");
        System.out.println("Saldo inicial CP: R$" + String.format("%.2f", cp.getSaldo()));
        cp.depositar(100.0);
        cp.sacar(700.0); 
        cp.sacar(200.0);
        System.out.println("Saldo atual CP: R$" + String.format("%.2f", cp.getSaldo()));
    }
}
