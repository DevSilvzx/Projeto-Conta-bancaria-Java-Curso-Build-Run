package Tech.BuildeRun.ContaBancariasimpli;

public class ContaBancaria {

    private String cpf;
    private String nomeCompleto;
    private double saldo;

    public ContaBancaria(String cpf, String nomeCompleto) {
        this.cpf = cpf;
        this.nomeCompleto = nomeCompleto;
        this.saldo= 0;
    }
    public double verSaldo(){
        System.out.println("Saldo da conta " + this.nomeCompleto + " R$: " + this.saldo);
        return this.saldo;
    }

    public double depositar(double valor){
        this.saldo += valor;
        System.out.println("Deposito de" + " R$: " + valor + " recebido, o saldo atual é R$: " + this.saldo);
        return this.saldo;
    }

    public double sacar(double valor){
        this.saldo -= valor;
        System.out.println("Saque de R$:" + valor + " realizado, o saldo ataul é R$: " + this.saldo);
        return this.saldo;
    }
    public void transferir(double valor, ContaBancaria contaDD){
        sacar(valor);
        contaDD.depositar(valor);
    }



    public void status () {
        System.out.println("CPF: " + this.cpf);
        System.out.println("Nome: " + this.nomeCompleto);
        System.out.println("Saldo: " + this.saldo);
    }

}
