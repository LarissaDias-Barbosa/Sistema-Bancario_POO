import java.math.BigDecimal;

public class BancoDigital extends Banco {

    public BancoDigital(String nomeInstituicao, String endereco, double cep) {
        super(nomeInstituicao, endereco, cep);
    }

    @Override
    public void tipoAtendimento() {
        System.out.println("Está instituição não possui agências físicas");
    }
}
