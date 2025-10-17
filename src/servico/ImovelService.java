package servico;

import entidade.Imovel;
import entidade.Inquilino;
import entidade.Proprietario;

import java.util.ArrayList;
import java.util.List;

public class ImovelService {
    private List<Imovel> imoveis = new ArrayList<>();

    public void cadastrarImovel(Imovel imovel, Proprietario proprietario) {
        if(imovel.getProprietario().equals(proprietario)) {
            imoveis.add(imovel);
            System.out.println("Imóvel cadastrado com sucesso!");
        } else {
            System.out.println("Erro: apenas o proprietário pode cadastrar este imóvel.");
        }
    }

    public void deletarImovel(int numero, Proprietario proprietario) {
        Imovel imovelEncontrado = buscarImovelPeloNumero(numero);

        if(imovelEncontrado.getProprietario().equals(proprietario)) {
            imoveis.remove(imovelEncontrado);
            System.out.println("Imóvel deletado com sucesso!");
        } else {
            System.out.println("Erro: apenas o proprietário pode deletar este imóvel.");
        }
    }

    public void alugarImovel(Imovel imovel, Inquilino inquilino) {
        if(!imovel.isAlugado()) {
            imovel.setInquilino(inquilino);
            imovel.setAlugado(true);
            System.out.println("Imóvel alugado para " + inquilino.getNome());
        } else {
            System.out.println("Imóvel já está alugado.");
        }
    }

    public void disponibilizarImovel(Imovel imovel) {
        if(imovel.isAlugado()) {
            System.out.println("Imóvel liberado do inquilino " + imovel.getInquilino().getNome());
            imovel.setInquilino(null);
            imovel.setAlugado(false);
        } else {
            System.out.println("Imóvel já está disponível.");
        }
    }

    public void listarImoveis() {
        if(imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
        } else {
            for (Imovel imovel : imoveis) {
                String disponibilidade = "";

                if (imovel instanceof entidade.Casa) {
                    disponibilidade = ((entidade.Casa) imovel).consultarDisponibilidade();
                } else if (imovel instanceof entidade.Apartamento) {
                    disponibilidade = ((entidade.Apartamento) imovel).consultarDisponibilidade();
                }

                System.out.println(imovel.getNumero() + " " + imovel.getEndereco() + " - " + disponibilidade);
            }
        }
    }

    public void listarImoveisAlugados() {
        for(Imovel imovel : imoveis) {
            if(imovel.isAlugado()) {
                System.out.println(imovel.getNumero() + " " + imovel.getEndereco() + " - " + "Está alugado por: " + imovel.getInquilino().getNome());
            }
        }
    }

    public Imovel buscarImovelPeloNumero(int numero){
        Imovel imovelEncontrado = null;
        for (Imovel imovel : imoveis) {
            if (imovel.getNumero() == numero) {
                imovelEncontrado = imovel;
                break;
            }
        }
        return imovelEncontrado;
    }
}
