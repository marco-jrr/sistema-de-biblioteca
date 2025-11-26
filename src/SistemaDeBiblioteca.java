import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaDeBiblioteca {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Livro> listaLivros = new ArrayList<>();
    private static int opcao;

    public static void main(String[] args) {
        while (true) {
            exibirMenu();
            System.out.print("\nEscolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;

                case 2:
                    listarLivros();
                    break;

                case 3:
                    buscarLivroPorTitulo();
                    break;

                case 4:
                    atualizarLivro();
                    break;

                case 5:
                    emprestarLivro();
                    break;

                case 6:
                    devolverLivro();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }


    //---------------------------- MÉTODOS ESTRUTURADOS ----------------------------
    private static void exibirMenu(){
        System.out.println("""
                ------------------ MENU ------------------
                1 - Cadastrar Livro
                2 - Listar Livros
                3 - Buscar Livro por Título
                4 - Atualizar Livro
                5 - Emprestar Livro
                6 - Devolver Livro
                0 - Sair""");
    }

    private static void cadastrarLivro() {
        System.out.print("Informe o título do livro: ");
        String titulo = scanner.nextLine();

        System.out.print("Informe o autor do livro: ");
        String autor = scanner.nextLine();

        System.out.print("Informe o ano do livro: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        Livro novoLivro = new Livro(titulo, autor, ano);
        listaLivros.add(novoLivro);
        System.out.println("Livro cadastrado com sucesso.");
    }

    private static void listarLivros() {
        int contLivro = 0;

        if (!listaLivros.isEmpty()) {
            System.out.println("\nLista de Livros:");

            for (Livro livro : listaLivros) {
                contLivro++;
                System.out.println("[" + contLivro + "] " + livro.toString());
            }
        } else {
            System.out.println("Nenhum registro encontrado.");
        }
    }

    private static void buscarLivroPorTitulo() {
        System.out.print("\nInforme o título do livro: ");
        String tituloFiltro = scanner.nextLine();
        int cont = 0;

        List<Livro> livrosFiltrados = new ArrayList<>();
        for (Livro livro : listaLivros) {
            if (livro.getTitulo().toLowerCase().contains(tituloFiltro.toLowerCase())) {
                livrosFiltrados.add(livro);
            }
        }

        if (!livrosFiltrados.isEmpty()) {
            System.out.println("\nLivro(s) Encontrado(s):");
            for (Livro livrofiltrado : livrosFiltrados){
                cont++;
                System.out.println("[" + cont + "] " + livrofiltrado.toString());
            }
        } else {
            System.out.println("Nenhum registro encontrado.");
        }
    }

    private static void atualizarLivro() {
        listarLivros();
        System.out.print("\nInforme o número do livro da lista que deseja atualizar: ");
        int numLivro = scanner.nextInt();
        scanner.nextLine();

        if (numLivro < 1 || numLivro > listaLivros.size()) {
            System.out.println("Número inválido.");
            return;
        }

        Livro livroAtualizar = listaLivros.get(numLivro - 1);
        System.out.println("\nLivro selecionado:");
        System.out.println(livroAtualizar);

        System.out.println("\nO que deseja alterar?");
        System.out.println("1 - Título");
        System.out.println("2 - Autor");
        System.out.println("3 - Ano");
        System.out.println("4 - Cancelar");
        System.out.print("Escolha: ");
        int opcaoAtualizar = scanner.nextInt();
        scanner.nextLine();

        switch (opcaoAtualizar) {
            case 1:
                System.out.print("\nInforme o novo título: ");
                String novoTitulo = scanner.nextLine();
                livroAtualizar.setTitulo(novoTitulo);
                System.out.println("\nTítulo atualizado com sucesso.");
                break;

            case 2:
                System.out.print("\nInforme o novo autor: ");
                String novoAutor = scanner.nextLine();
                livroAtualizar.setAutor(novoAutor);
                System.out.println("\nAutor atualizado com sucesso.");
                break;

            case 3:
                System.out.print("\nInforme o novo ano: ");
                int novoAno = scanner.nextInt();
                scanner.nextLine();
                livroAtualizar.setAno(novoAno);
                System.out.println("\nAno atualizado com sucesso.");
                break;

            case 4:
                System.out.println("\nCancelando...");
                break;

            default:
                System.out.println("\nOpção inválida.");
        }
    }

    private static void emprestarLivro() {
        if (listaLivros.isEmpty()){
            System.out.println("Não há livros cadastrados.");
            return;
        }

        System.out.println("Livros disponíveis:");
        listarLivros();

        System.out.print("\nInforme o número do livro que deseja emprestar: ");
        int numEmprestar = scanner.nextInt();
        scanner.nextLine();

        if (numEmprestar < 1 || numEmprestar > listaLivros.size()){
            System.out.println("Número inválido.");
            return;
        }

        Livro livroSelecionado = listaLivros.get(numEmprestar - 1);

        if (livroSelecionado.getEmprestado()){
            System.out.println("Este livro já está emprestado.");
            return;
        } else {
            livroSelecionado.setEmprestado(true);
            System.out.println("Livro emprestado com sucesso.");
        }
    }

    private static void devolverLivro() {
        if (listaLivros.isEmpty()){
            System.out.println("Não há livros cadastrados.");
            return;
        }

        System.out.println("Livros disponíveis:");
        listarLivros();

        System.out.print("\nInforme o número do livro que deseja devolver: ");
        int numDevolver = scanner.nextInt();
        scanner.nextLine();

        if (numDevolver < 1 || numDevolver > listaLivros.size()){
            System.out.println("Número inválido.");
            return;
        }

        Livro livroSelecionado = listaLivros.get(numDevolver - 1);

        if (livroSelecionado.getEmprestado()){
            livroSelecionado.setEmprestado(false);
            System.out.println("Livro devolvido com sucesso.");
        } else {
            System.out.println("O livro já está disponível.");
            return;
        }
    }
}
