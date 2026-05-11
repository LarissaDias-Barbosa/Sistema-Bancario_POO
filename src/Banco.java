import java.math.BigDecimal;

public class Banco {

    private String nomeInstituicao;
    private String endereco;
    private double cep;

    public Banco(String nomeInstituicao, String endereco, double cep) {
        this.nomeInstituicao = nomeInstituicao;
        this.endereco = endereco;
        this.cep = cep;
    }

    public String getNomeInstituicao() {
        return nomeInstituicao;
    }

    public void setNomeInstituicao(String nomeInstituicao) {
        this.nomeInstituicao = nomeInstituicao;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public double getCep() {
        return cep;
    }

    public void setCep(double cep) {
        this.cep = cep;
    }

    public void tipoAtendimento(){

    }

}