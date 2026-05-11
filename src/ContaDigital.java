import java.math.BigDecimal;

public class ContaDigital extends Conta implements AtualizaSaldo{

    public ContaDigital(String instituicao, double saque, double salto, double deposito) {
        super(instituicao, saque, salto, deposito);
    }


    @Override
    public void deposito(double valor) {
        setSaldo(getSaldo() +valor);
        System.out.println("Depósito realizado com sucesso");
    }

    @Override
    public void saque(double valor) {
        if (getSaldo()>= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque realizado com sucesso");
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    @Override
    public void atualizandoSaldo(double valor) {
       if(getSaldo() >= valor) {
           setSaldo(getSaldo() - valor);
           System.out.println("Saldo atualizado: " + getSaldo());
       }
    }
}
