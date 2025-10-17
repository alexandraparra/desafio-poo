package entidade;

public abstract class Imovel {

    protected String endereco;

    protected int numero;

    protected boolean alugado;

    private Proprietario proprietario;

    private int valorAluguel;

    private Inquilino inquilino;

    public Imovel(String endereco, int numero, Proprietario proprietario, int valorAluguel) {
        this.endereco = endereco;
        this.numero = numero;
        this.alugado = false;
        this.proprietario = proprietario;
        this.valorAluguel = valorAluguel;
        this.inquilino = null;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }

    public Inquilino getInquilino() {
        return inquilino;
    }

    public void setInquilino(Inquilino inquilino) {
        this.inquilino = inquilino;
    }

    public abstract boolean estaAlugado();

    public String contatoProprietario(){
        return "Contato do proprietário: " + this.proprietario.getTelefone();
    }

    public Integer calcularAluguel(int quantidadeMeses){
        if(quantidadeMeses>=12)
            this.valorAluguel *=0.95;

        return quantidadeMeses * valorAluguel;
    }
}
