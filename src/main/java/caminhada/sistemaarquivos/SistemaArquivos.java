package caminhada.sistemaarquivos;


import java.util.Scanner;

public class SistemaArquivos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UsuarioDao usuarioDAO = new UsuarioDao();
        ArquivoDao arquivoDAO = new ArquivoDao();
        VisualizacaoDAO visDAO = new VisualizacaoDAO();

        int opcao;

        do {
            System.out.println("SISTEMA DE ARQUIVOS");
            System.out.println("1 Cadastrar usuário");
            System.out.println("2  Enviar arquivo");
            System.out.println("3 Visualizar arquivo");
            System.out.println("4  Listar usuários");
            System.out.println("5  Listar arquivos");
            System.out.println("6  Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    usuarioDAO.inserir(new Usuario(nome, email));
                    System.out.println("✅ Usuário cadastrado!");
                    break;

                case 2:
                    System.out.print("Nome do arquivo: ");
                    String nomeArq = sc.nextLine();

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();

                    System.out.print("ID do usuário: ");
                    int idUsuario = sc.nextInt();
                    sc.nextLine();

                    arquivoDAO.inserir(new Arquivo(nomeArq, tipo, idUsuario));
                    System.out.println(" Arquivo enviado!");
                    break;

                case 3:
                    System.out.print("ID do usuário: ");
                    int idUserVis = sc.nextInt();

                    System.out.print("ID do arquivo: ");
                    int idArqVis = sc.nextInt();
                    sc.nextLine();

                    visDAO.inserir(new Visualizacao(idUserVis, idArqVis));
                    System.out.println("👁️ Visualização registrada!");
                    break;

                case 4:
                    System.out.println("USUÁRIOS:");
                    usuarioDAO.listar();
                    break;

                case 5:
                    System.out.println("ARQUIVOS:");
                    arquivoDAO.listar();
                    break;

                case 6:
                    System.out.println("Saindo");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 6);

        sc.close();
    }
}