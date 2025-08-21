package Tech.BuildeRun.ContaBancariasimpli;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaGabriel = new ContaBancaria("123456", "Gabriel Silva");
        ContaBancaria contaMatheus = new ContaBancaria("52130197817", "Matheus Augusto da Silva");

        contaMatheus.depositar(1200);
        contaMatheus.verSaldo();

        contaGabriel.depositar(100);
        contaGabriel.verSaldo();
    }
}
