package controle;

import entidade.Apartamento;
import entidade.Casa;
import entidade.Inquilino;
import entidade.Proprietario;
import servico.ImovelService;

import java.util.Scanner;

public class ImovelControle {
    private ImovelService imovelService = new ImovelService();
    private Scanner sc = new Scanner(System.in);

    public void menu(Proprietario proprietario) {
        int opcao;
        do {
            System.out.println("\n1 - Cadastrar Casa" +
                    "\n2 - Cadastrar Apartamento" +
                    "\n3 - Deletar Imóvel" +
                    "\n4 - Alugar Imóvel" +
                    "\n5 - Disponibilizar Imóvel" +
                    "\n6 - Listar Imóveis" +
                    "\n7 - Listar Imóveis Alugados" +
                    "\n0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {
                case 1:
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.print("Número: ");
                    int numero = sc.nextInt();
                    System.out.print("Valor mensal: ");
                    int valorAluguel = sc.nextInt();
                    Casa casa = new Casa(endereco, numero, proprietario, valorAluguel);
                    imovelService.cadastrarImovel(casa, proprietario);
                    break;
                case 2:
                    System.out.print("Endereço: ");
                    endereco = sc.nextLine();
                    System.out.print("Número: ");
                    numero = sc.nextInt();
                    System.out.print("Valor mensal: ");
                    valorAluguel = sc.nextInt();
                    Apartamento apartamento = new Apartamento(endereco, numero, proprietario, valorAluguel);
                    imovelService.cadastrarImovel(apartamento, proprietario);
                    break;
                case 3:
                    imovelService.listarImoveis();
                    System.out.print("Digite o número do imóvel para excluir: ");
                    int numeroDigitado = sc.nextInt();
                    imovelService.deletarImovel(numeroDigitado, proprietario);
                    break;
                case 4:
                    imovelService.listarImoveis();
                    System.out.print("Digite o número do imóvel para alugar: ");
                    int numeroImovel = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome do inquilino: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    Inquilino inquilino = new Inquilino(nome, telefone, cpf);
                    imovelService.alugarImovel(imovelService.buscarImovelPeloNumero(numeroImovel), inquilino);
                    break;
                case 5:
                    imovelService.listarImoveis();
                    System.out.print("Digite o número do imóvel para disponibilizar: ");
                    int numeroDisponivel = sc.nextInt();
                    imovelService.disponibilizarImovel(imovelService.buscarImovelPeloNumero(numeroDisponivel));
                    break;
                case 6:
                    imovelService.listarImoveis();
                    break;
                case 7:
                    imovelService.listarImoveisAlugados();
                    break;
            }
        } while(opcao != 0);
        sc.close();
    }
}
