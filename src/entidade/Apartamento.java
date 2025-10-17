package entidade;

public class Apartamento extends Imovel {

    public Apartamento(String endereco, int numero, Proprietario proprietario, int valorAluguel) {
        super(endereco, numero, proprietario, valorAluguel);
    }

    @Override
    public boolean estaAlugado() {
        System.out.println(consultarDisponibilidade());
        return this.alugado;
    }

    public String consultarDisponibilidade(){
        return this.alugado?"O apartamento de número " + this.numero + " está alugado"
                :"O apartamento de número " + this.numero + " está disponível";
    }
}