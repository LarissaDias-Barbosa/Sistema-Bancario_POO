import java.math.BigDecimal;

public abstract class Conta {

    private String instituicao;
    private double saque;
    private double saldo;
    private double deposito;

    public Conta(String instituicao, double saque, double salto, double deposito) {
        this.instituicao = instituicao;
        this.saque = saque;
        this.saldo = saldo;
        this.deposito = deposito;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public double getSaque() {
        return saque;
    }

    public void setSaque(double saque) {
        this.saque = saque;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getDeposito() {
        return deposito;
    }

    public void setDeposito(double deposito) {
        this.deposito = deposito;
    }

    public abstract void deposito(double valor);


    public abstract void saque(double valor);


}

