package view;

import service.GerenciadorFuncionarios;
import service.GerenciadorPonto;
import model.Funcionario;
import model.RegistroPonto;
import enums.TipoFuncionario;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class Menu {
    private Scanner scanner;
    private GerenciadorFuncionarios gerenciadorFunc;
    private GerenciadorPonto gerenciadorPonto;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.gerenciadorFunc = new GerenciadorFuncionarios();
        this.gerenciadorPonto = new GerenciadorPonto(gerenciadorFunc);
    }

    public void iniciar() {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║           BEM-VINDO AO PORTAL DE RH           ║");
        System.out.println("╚═══════════════════════════════════════╝");

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n Encerrando o sistema. Até logo!");
        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("          MENU PRINCIPAL");
        System.out.println("═══════════════════════════════════════");
        System.out.println("1. Cadastrar funcionário");
        System.out.println("2. Registrar ponto");
        System.out.println("3. Listar todos os funcionários");
        System.out.println("4. Buscar funcionário por ID");
        System.out.println("5. Ver registros de ponto");
        System.out.println("6. Remover funcionário");
        System.out.println("0. Sair");
        System.out.println("═══════════════════════════════════════");
        System.out.print("Escolha uma opção: ");
    }

    private int lerOpcao() {
        try {
            int opc = Integer.parseInt(scanner.nextLine().trim());
            return opc;
        } catch (Exception e) {
            return -1;
        }
    }

    private void processarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    cadastrarFuncionario();
                    break;
                case 2:
                    registrarPonto();
                    break;
                case 3:
                    listarFuncionarios();
                    break;
                case 4:
                    buscarFuncionario();
                    break;
                case 5:
                    verRegistrosPonto();
                    break;
                case 6:
                    removerFuncionario();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\n Opção inválida!");
            }
        } catch (Exception e) {
            System.out.println("\n Erro: " + e.getMessage());
        }
    }

    private void cadastrarFuncionario() {
        System.out.println("\n─── CADASTRAR FUNCIONÁRIO ───");

        TipoFuncionario.exibirOpcoes();
        System.out.print("Escolha o tipo (1-5): ");
        int tipoEscolhido = lerOpcao();

        TipoFuncionario tipo = TipoFuncionario.obterPorIndice(tipoEscolhido);
        if (tipo == null) {
            System.out.println(" Tipo inválido!");
            return;
        }

        System.out.print("Nome do funcionário: ");
        String nome = scanner.nextLine();

        try {
            Funcionario funcionario = gerenciadorFunc.criarFuncionario(tipo, nome);
            System.out.println("\n✓ Funcionário cadastrado com sucesso!");
            System.out.println(funcionario);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void registrarPonto() {
        System.out.println("\n─── REGISTRAR PONTO ───");

        System.out.print("ID do funcionário: ");
        String id = scanner.nextLine();

        System.out.print("Data (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();

        System.out.print("Horário de entrada (HH:mm): ");
        String entradaStr = scanner.nextLine();

        System.out.print("Horário de saída (HH:mm): ");
        String saidaStr = scanner.nextLine();

        try {
            LocalDate data = LocalDate.parse(dataStr, FORMATO_DATA);
            LocalTime entrada = LocalTime.parse(entradaStr, FORMATO_HORA);
            LocalTime saida = LocalTime.parse(saidaStr, FORMATO_HORA);

            gerenciadorPonto.registrarPonto(id, data, entrada, saida);

        } catch (DateTimeParseException e) {
            System.out.println(" Formato de data/hora inválido!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void listarFuncionarios() {
        System.out.println("\n─── LISTA DE FUNCIONÁRIOS ───");

        List<Funcionario> funcionarios = gerenciadorFunc.listarTodos();

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }

        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }
    }

    private void buscarFuncionario() {
        System.out.println("\n─── BUSCAR FUNCIONÁRIO ───");

        System.out.print("ID do funcionário: ");
        String id = scanner.nextLine();

        try {
            Funcionario funcionario = gerenciadorFunc.buscarPorId(id);
            System.out.println("\n" + funcionario);
            System.out.println("Total de registros de ponto: " +
                    funcionario.getRegistrosPonto().size());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void verRegistrosPonto() {
        System.out.println("\n─── REGISTROS DE PONTO ───");

        System.out.print("ID do funcionário: ");
        String id = scanner.nextLine();

        try {
            Funcionario funcionario = gerenciadorFunc.buscarPorId(id);

            var registros = funcionario.getRegistrosPonto();

            if (registros.isEmpty()) {
                System.out.println("Nenhum registro de ponto encontrado.");
                return;
            }

            System.out.println("\nFuncionário: " + funcionario.getNome());
            System.out.println("─────────────────────────────────────");
            for (RegistroPonto r : registros) {
                System.out.println(r);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void removerFuncionario() {
        System.out.println("\n─── REMOVER FUNCIONÁRIO ───");

        System.out.print("ID do funcionário: ");
        String id = scanner.nextLine();

        try {
            Funcionario funcionario = gerenciadorFunc.buscarPorId(id);
            System.out.println("\n" + funcionario);

            System.out.print("\nConfirma remoção? (S/N): ");
            String confirmacao = scanner.nextLine();

            if (confirmacao.equalsIgnoreCase("S")) {
                gerenciadorFunc.remover(id);
                System.out.println("✓ Funcionário removido com sucesso!");
            } else {
                System.out.println("Operação cancelada.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
}
