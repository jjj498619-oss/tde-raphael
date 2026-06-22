import java.util.Scanner;

// TRABALHO 23/06/2026

// Objeto: Livro
class Livro {
    private int id;
    private String titulo;
    private String autor;
    private int ano;

    public Livro(int id, String titulo, String autor, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return String.format("[ID: %-4d] | Título: %-30s | Autor: %-20s | Ano: %d",
                id, titulo, autor, ano);
    }
}

public class Principal {

    private static Livro[] livros = new Livro[100];
    private static int totalLivros = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarDadosExemplo();
        int opcao;

        do {
            exibirMenu();
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    listarLivros();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    buscarPorTitulo();
                    break;
                case 0:
                    System.out.println("\nEncerrando o sistema.");
                    break;
                default:
                    System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n======================================");
        System.out.println(" SISTEMA DE BIBLIOTECA - GRUPO G2 ");
        System.out.println("======================================");
        System.out.println("1. Cadastrar Novo Livro");
        System.out.println("2. Listar Todos os Livros");
        System.out.println("3. Buscar Livro por ID");
        System.out.println("4. Buscar Livro por Título");
        System.out.println("0. Sair");
        System.out.println("======================================");
    }

    private static void inicializarDadosExemplo() {
        livros[totalLivros++] = new Livro(101, "O Alquimista", "Paulo Coelho", 1988);
        livros[totalLivros++] = new Livro(204, "Dom Casmurro", "Machado de Assis", 1899);
        livros[totalLivros++] = new Livro(150, "Ensaio Sobre a Cegueira", "José Saramago", 1995);
        livros[totalLivros++] = new Livro(302, "1984", "George Orwell", 1949);
        livros[totalLivros++] = new Livro(105, "O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);
        livros[totalLivros++] = new Livro(412, "Grande Sertão: Veredas", "Guimarães Rosa", 1956);
        livros[totalLivros++] = new Livro(255, "Cem Anos de Solidão", "Gabriel García Márquez", 1967);
        livros[totalLivros++] = new Livro(118, "O Senhor dos Anéis", "J.R.R. Tolkien", 1954);
    }

    private static void cadastrarLivro() {
        System.out.println("\n--- CADASTRAR NOVO LIVRO ---");

        try {
            System.out.print("Digite o ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            for (int i = 0; i < totalLivros; i++) {
                if (livros[i].getId() == id) {
                    System.out.println("Já existe um livro com esse ID.");
                    return;
                }
            }

            System.out.print("Digite o título: ");
            String titulo = scanner.nextLine().trim();

            System.out.print("Digite o autor: ");
            String autor = scanner.nextLine().trim();

            System.out.print("Digite o ano: ");
            int ano = Integer.parseInt(scanner.nextLine());

            livros[totalLivros++] = new Livro(id, titulo, autor, ano);

            System.out.println("Livro cadastrado com sucesso!");

        } catch (NumberFormatException e) {
            System.out.println("ID e ano devem ser números inteiros.");
        }
    }

    private static void listarLivros() {
        System.out.println("\n--- LIVROS CADASTRADOS ---");

        if (totalLivros == 0) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (int i = 0; i < totalLivros; i++) {
            System.out.println(livros[i]);
        }
    }

    private static void buscarPorId() {
        System.out.println("\n--- BUSCA POR ID ---");

        try {
            System.out.print("Digite o ID: ");
            int idBusca = Integer.parseInt(scanner.nextLine());

            int esquerda = 0;
            int direita = totalLivros - 1;
            Livro encontrado = null;

            while (esquerda <= direita) {

                if (livros[esquerda].getId() == idBusca) {
                    encontrado = livros[esquerda];
                    break;
                }

                if (esquerda != direita && livros[direita].getId() == idBusca) {
                    encontrado = livros[direita];
                    break;
                }

                esquerda++;
                direita--;
            }

            if (encontrado != null) {
                System.out.println("Livro encontrado:");
                System.out.println(encontrado);
            } else {
                System.out.println("Livro não encontrado.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um ID válido.");
        }
    }

    private static void buscarPorTitulo() {
        System.out.println("\n--- BUSCA POR TÍTULO ---");

        System.out.print("Digite o título ou parte dele: ");
        String termoBusca = scanner.nextLine().toLowerCase().trim();

        int esquerda = 0;
        int direita = totalLivros - 1;
        Livro encontrado = null;

        while (esquerda <= direita) {

            if (livros[esquerda].getTitulo().toLowerCase().contains(termoBusca)) {
                encontrado = livros[esquerda];
                break;
            }

            if (esquerda != direita &&
                    livros[direita].getTitulo().toLowerCase().contains(termoBusca)) {
                encontrado = livros[direita];
                break;
            }

            esquerda++;
            direita--;
        }

        if (encontrado != null) {
            System.out.println("Livro encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("Livro não encontrado.");
        }
    }
}