
public class Principal {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Kleber da Silva", 1000);
        conta.mostrar_saldo();
        conta.sacar(2000);
        conta.depositar(1500);
        conta.mostrar_saldo();
        conta.sacar(2000);
        conta.mostrar_saldo();
    }
}
