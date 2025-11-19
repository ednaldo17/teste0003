package ProjetoP2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Catalogo cat = new Catalogo();
        Usuario usuario = null; // <-- declarado aqui

        int opcao = 0;

        while (opcao != 15) {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Cadastrar Filme");
            System.out.println("2. Cadastrar Série");
            System.out.println("3. Listar Mídias");
            System.out.println("4. Buscar mídia por ID");
            System.out.println("5. Buscar mídia por gênero");
            System.out.println("6. Remover mídia por ID");
            System.out.println("7. Marcar mídia como assistida");
            System.out.println("8. Listar mídias mais assistidas");
            System.out.println("9. Criar usuário / Fazer login");
            System.out.println("10. Adicionar favorito");
            System.out.println("11. Remover favorito");
            System.out.println("12. Listar favoritos");
            System.out.println("13. Avaliar mídia");
            System.out.println("14. Ver histórico");
            System.out.println("15. Sair");
            System.out.print("Digite a opção desejada: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarFilme(cat, scanner);
                    break;
                case 2:
                    cadastrarSerie(cat, scanner);
                    break;
                case 3:
                    cat.listarMidias();
                    break;
                case 4:
                    buscarPorId(cat, scanner);
                    break;
                case 5:
                    buscarPorGenero(cat, scanner);
                    break;
                case 6:
                    removerPorId(cat, scanner);
                    break;
                case 7:
                    marcarComoAssistida(cat, usuario, scanner);
                    break;
                case 8:
                    cat.listarMaisAssistidas();
                    break;
                case 9:
                    usuario = criarOuLogarUsuario(scanner);
                    break;
                case 10:
                    adicionarFavorito(cat, usuario, scanner);
                    break;
                case 11:
                    removerFavorito(cat, usuario, scanner);
                    break;
                case 12:
                    if (usuario != null) usuario.listarFavoritos();
                    else System.out.println("Faça login primeiro.");
                    break;
                case 13:
                    avaliarMidia(cat, usuario, scanner);
                    break;
                case 14:
                    if (usuario != null) usuario.visualizarHistorico();
                    else System.out.println("Faça login primeiro.");
                    break;
                case 15:
                    System.out.println("Programa finalizando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }

    public static void cadastrarFilme(Catalogo cat, Scanner scanner) {
        System.out.println("\n--- Cadastro de Filme ---");

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Gênero: ");
        String genero = scanner.nextLine();

        System.out.print("Elenco: ");
        String elenco = scanner.nextLine();

        System.out.print("Ano de lançamento: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ano válido: ");
            scanner.nextLine();
        }
        int ano = scanner.nextInt();
        scanner.nextLine(); // limpa o newline

        System.out.print("Avaliação: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite uma nota válida (ex: 8.5): ");
            scanner.nextLine();
        }
        double avaliacao = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Sinopse: ");
        String sinopse = scanner.nextLine();

        System.out.print("Duração (minutos): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite a duração em minutos: ");
            scanner.nextLine();
        }
        int duracao = scanner.nextInt();
        scanner.nextLine(); // limpa o newline

        System.out.print("Diretor: ");
        String diretor = scanner.nextLine();

        Filme f = new Filme(titulo, genero, elenco, ano, avaliacao, sinopse, duracao, diretor);
        cat.adicionarMidia(f);
    }

    public static void cadastrarSerie(Catalogo cat, Scanner scanner) {
        System.out.println("\n--- Cadastro de Série ---");

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Gênero: ");
        String genero = scanner.nextLine();

        System.out.print("Elenco: ");
        String elenco = scanner.nextLine();

        System.out.print("Ano de lançamento: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ano válido: ");
            scanner.nextLine();
        }
        int ano = scanner.nextInt();
        scanner.nextLine(); // limpa o newline

        System.out.print("Avaliação: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite uma nota válida (ex: 8.3): ");
            scanner.nextLine();
        }
        double avaliacao = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Sinopse: ");
        String sinopse = scanner.nextLine();

        System.out.print("Número de temporadas: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido de temporadas: ");
            scanner.nextLine();
        }
        int temporadas = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Episódios totais: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido de episódios: ");
            scanner.nextLine();
        }
        int episodios = scanner.nextInt();
        scanner.nextLine();

        Serie s = new Serie(titulo, genero, elenco, ano, avaliacao, sinopse, temporadas, episodios);
        cat.adicionarMidia(s);
    }

    public static void buscarPorId(Catalogo cat, Scanner scanner) {
        System.out.print("Digite o ID: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ID válido: ");
            scanner.nextLine();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        cat.buscarPorId(id);
    }

    public static void buscarPorGenero(Catalogo cat, Scanner scanner) {
        System.out.print("Digite o gênero: ");
        String genero = scanner.nextLine();

        cat.buscarPorGenero(genero);
    }

    public static void removerPorId(Catalogo cat, Scanner scanner) {
        System.out.print("Digite o ID da mídia a remover: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ID válido: ");
            scanner.nextLine();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        cat.removerMidiaPorId(id);
    }

    public static Usuario criarOuLogarUsuario(Scanner scanner) {
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.println("Usuário logado/criado com sucesso!");
        return new Usuario(email, senha);
    }

    public static void marcarComoAssistida(Catalogo cat, Usuario usuario, Scanner scanner) {
        if (usuario == null) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("ID da mídia assistida: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ID válido: ");
            scanner.nextLine();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Midia m = cat.buscarPorId(id);

        if (m != null) {
            usuario.marcarComoAssistido(m);
        }
    }

    public static void adicionarFavorito(Catalogo cat, Usuario usuario, Scanner scanner) {
        if (usuario == null) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("ID da mídia para favoritar: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ID válido: ");
            scanner.nextLine();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Midia m = cat.buscarPorId(id);

        if (m != null) usuario.adicionarFavorito(m);
    }

    public static void removerFavorito(Catalogo cat, Usuario usuario, Scanner scanner) {
        if (usuario == null) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("ID da mídia para remover dos favoritos: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ID válido: ");
            scanner.nextLine();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Midia m = cat.buscarPorId(id);

        if (m != null) usuario.removerFavorito(m);
    }

    public static void avaliarMidia(Catalogo cat, Usuario usuario, Scanner scanner) {
        if (usuario == null) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("ID da mídia que deseja avaliar: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um ID válido: ");
            scanner.nextLine();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nova nota: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite uma nota válida (ex: 7.5): ");
            scanner.nextLine();
        }
        double nota = scanner.nextDouble();
        scanner.nextLine();

        Midia m = cat.buscarPorId(id);

        if (m != null) usuario.avaliarMidia(m, nota);
    }
}
