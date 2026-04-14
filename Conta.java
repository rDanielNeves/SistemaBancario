public class Conta {
    private String titular;
    private double saldo;
    public Conta(String titular){
        this.titular = titular;
        this.saldo = 0.0;
    }
    public void depositar(double valor){
        if (valor > 0){
            saldo += valor;
            System.out.println("Depósito realizado!");
        } else{
            System.out.println("Valor invalido!");
        }
    }
    public void sacar(double valor){
        if(valor <= saldo){
            System.out.println("Valor inválido!");
        } else if (valor > saldo){
            System.out.println("Saldo insuficiente!");
        } else{
            saldo -= valor;
            System.out.println("Saque realizado!");
        }
    }
    public void exibirSaldo(){
        System.out.println("Titular: " + titular);
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }
}
