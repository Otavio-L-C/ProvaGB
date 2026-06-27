

public class ContaBancaria
{
    protected String titular;
    private float saldo;
    
    public ContaBancaria(String titular, float saldo)
    {
        this.titular = titular;
        this.saldo = saldo;
    }

    
    public void depositar(int valor)
    {
        saldo = saldo + valor;
    }
    
    public void sacar(int valor)
    {
        if(valor > saldo){
            System.out.println("Saldo insuficiente.\n");
        }
        else{
            saldo = saldo - valor;
            System.out.println("Saque com sucesso.\n");
        }
    }
    
    public void mostrar_saldo()
    {
        System.out.println("Saldo: " + saldo + "\n");
    }
}
