package Dominio;

public class Cliente extends AbsPessoaFisica {
    private String numeroCartao;

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public Cliente(){}

    public Cliente(int codigo, 
        String nome, 
        String cpf, 
        String email, 
        String numeroCartao){
        
        super(codigo, nome, cpf, email);
        this.numeroCartao = numeroCartao;
    }
    
}
