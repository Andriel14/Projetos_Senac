
import java.util.Scanner;

class livro {

    String titulo;
    String autor;
    String categoria;
    int anoPublicacao;
    int identificador;

    public livro(String titulo, String autor, String categoria, int anoPublicacao, int identificador) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anoPublicacao = anoPublicacao;
        this.identificador = identificador;
    }
}

class usuario {

    String nome;
    String cpf;
    String tipo;
    int idUsuario;

    public usuario(String nome, String cpf, String tipo, int idUsuario) {
        this.nome = nome;
        this.cpf = cpf;
        this.tipo = tipo;
        this.idUsuario = idUsuario;
    }
}

class emprestimo {

    int idEmprestimo;
    int idUsuario;
    int idLivro;
    String dataEmprestimo;
    String dataDevolucao;

    public emprestimo(int idEmprestimo, int idUsuario, int idLivro, String dataEmprestimo, String dataDevolucao) {
        this.idEmprestimo = idEmprestimo;
        this.idUsuario = idUsuario;
        this.idLivro = idLivro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }
}

public class minhaBiblioteca {

    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        // criando livros
        livro livro1 = new livro("Capitão américa : O soldado invernal", "Stan Lee", "Ação", 2020, 1);
        livro livro2 = new livro(" Velozes e furiosos : Desafio em Tóquio", "Gary Scott Thompson", "Ação", 2006, 2);

        int opcao;

        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Cadastrar Usuário");
            System.out.println("3 - Realizar Empréstimo");
            System.out.println("4 - Devolver Livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Scanner.nextInt();

            switch (opcao) {
                case 1:
                    // Lógica para cadastrar livro
                    System.out.println( "Digite o título do livro: ");
                    String titulo = Scanner.next();
                    System.out.println( "Digite o autor do livro: ");
                    String autor = Scanner.next();
                    System.out.println( "Digite a categoria do livro: ");
                    String categoria = Scanner.next();
                    System.out.println( "Digite o ano de publicação do livro: ");
                    int anoPublicacao = Scanner.nextInt();
                    System.out.println( "Digite o identificador do livro: ");
                    int identificador = Scanner.nextInt();
                    break;
                case 2:
                    // Lógica para cadastrar usuário
                    break;
                case 3:
                    // Lógica para realizar empréstimo
                    break;
                case 4:
                    // Lógica para devolver livro
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

    }
}
