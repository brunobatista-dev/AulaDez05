public class ContaBancaria {
    // Atributos sugeridos
    String titular;
    String numeroConta;
    double saldo;

  
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Erro: O valor do depósito deve ser maior que zero.");
        }
    }

  
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Erro: Saldo insuficiente para realizar o saque de R$ " + valor);
        }
    }


    public void exibirExtrato() {
        System.out.println("====== Extrato ======");
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
    }
}