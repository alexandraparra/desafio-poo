import controle.ImovelControle;
import entidade.Proprietario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome do proprietário: ");
        String nome = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        Proprietario proprietario = new Proprietario(nome, telefone, cpf);
        ImovelControle controle = new ImovelControle();
        controle.menu(proprietario);
    }
}