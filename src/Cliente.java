public class Cliente {

    private Long id;
    private String nome;
    private String documento;
    private Long numeroConta;

    public Cliente(String nome, String documento, Long numeroConta){
        this.nome = nome;
        this.documento = documento;
        this.numeroConta = numeroConta;
    }

    public Cliente(Long id, String nome, String documento, Long numeroConta) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.numeroConta = numeroConta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Long getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(Long numeroConta) {
        this.numeroConta = numeroConta;
    }
}
