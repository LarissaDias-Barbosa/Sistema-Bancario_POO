public interface AtualizaSaldo {

     public void atualizandoSaldo(double valor);

    default void statusSaldo(){
        System.out.println("Verificando saldo...");
    }
}
