package entidade;

public class Casa extends Imovel {

    public Casa(String endereco, int numero, Proprietario proprietario, int valorAluguel) {
        super(endereco, numero, proprietario, valorAluguel);
    }

    @Override
    public boolean estaAlugado() {
        System.out.println(consultarDisponibilidade());
        return this.alugado;
    }

    public String consultarDisponibilidade(){
        return this.alugado? "A casa está alugada": "A casa está disponível";
    }
}