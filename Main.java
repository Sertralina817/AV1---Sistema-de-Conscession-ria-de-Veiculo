import exception.AnoInvalidoException;
import exception.CpfInvalidoException;
import model.*;
import service.ConcessionariaService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static ConcessionariaService service = new ConcessionariaService();

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 11) {
            System.out.println("\n========= CONCESSIONÁRIA =========");
            System.out.println("1 - Cadastrar Veículo");
            System.out.println("2 - Cadastrar Cliente");
            System.out.println("3 - Editar Veículo");
            System.out.println("4 - Editar Cliente");
            System.out.println("5 - Deletar Veículo");
            System.out.println("6 - Deletar Cliente");
            System.out.println("7 - Listar Veículos");
            System.out.println("8 - Listar Clientes");
            System.out.println("9 - Realizar Venda");
            System.out.println("10 - Histórico de Vendas");
            System.out.println("11 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
                switch (opcao) {
                    case 1 -> cadastrarVeiculo();
                    case 2 -> cadastrarCliente();
                    case 3 -> editarVeiculo();
                    case 4 -> editarCliente();
                    case 5 -> deletarVeiculo();
                    case 6 -> deletarCliente();
                    case 7 -> listarVeiculos();
                    case 8 -> listarClientes();
                    case 9 -> realizarVenda();
                    case 10 -> historicoVendas();
                    case 11 -> System.out.println("Encerrando... 👋");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite um número válido.");
            } catch (AnoInvalidoException | CpfInvalidoException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private static void cadastrarVeiculo() {
        System.out.print("Tipo (1-Carro, 2-Moto, 3-Utilitário): ");
        int tipo = Integer.parseInt(sc.nextLine());
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Fabricante: ");
        String fabricante = sc.nextLine();
        System.out.print("Ano: ");
        int ano = Integer.parseInt(sc.nextLine());

        Veiculo v;
        switch (tipo) {
            case 1 -> {
                System.out.print("Número de portas: ");
                int portas = Integer.parseInt(sc.nextLine());
                v = new Carro(modelo, fabricante, ano, portas);
            }
            case 2 -> {
                System.out.print("Cilindradas: ");
                int cil = Integer.parseInt(sc.nextLine());
                v = new Moto(modelo, fabricante, ano, cil);
            }
            case 3 -> {
                System.out.print("Capacidade de carga (kg): ");
                double carga = Double.parseDouble(sc.nextLine());
                v = new Utilitario(modelo, fabricante, ano, carga);
            }
            default -> {
                System.out.println("Tipo inválido.");
                return;
            }
        }
        service.adicionarVeiculo(v);
        System.out.println("✅ Veículo cadastrado!");
    }

    private static void cadastrarCliente() {
        System.out.print("Tipo (1-Pessoa Física, 2-Pessoa Jurídica): ");
        int tipo = Integer.parseInt(sc.nextLine());
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print(tipo == 1 ? "CPF: " : "CNPJ: ");
        String doc = sc.nextLine();
        System.out.print("Contato: ");
        String contato = sc.nextLine();

        Cliente c = (tipo == 1)
                ? new PessoaFisica(nome, doc, contato)
                : new PessoaJuridica(nome, doc, contato);
        service.adicionarCliente(c);
        System.out.println("✅ Cliente cadastrado!");
    }

    private static void editarVeiculo() {
        listarVeiculos();
        if (service.getVeiculos().isEmpty()) return;
        System.out.print("Índice do veículo: ");
        int i = Integer.parseInt(sc.nextLine());
        Veiculo v = service.buscarVeiculo(i);
        System.out.print("Novo modelo (" + v.getModelo() + "): ");
        v.setModelo(sc.nextLine());
        System.out.print("Novo fabricante (" + v.getFabricante() + "): ");
        v.setFabricante(sc.nextLine());
        System.out.print("Novo ano (" + v.getAnoFabricacao() + "): ");
        v.setAnoFabricacao(Integer.parseInt(sc.nextLine()));
        System.out.println("✅ Veículo atualizado.");
    }

    private static void editarCliente() {
        listarClientes();
        if (service.getClientes().isEmpty()) return;
        System.out.print("Índice do cliente: ");
        int i = Integer.parseInt(sc.nextLine());
        Cliente c = service.buscarCliente(i);
        System.out.print("Novo nome (" + c.getNome() + "): ");
        c.setNome(sc.nextLine());
        System.out.print("Novo contato (" + c.getContato() + "): ");
        c.setContato(sc.nextLine());
        System.out.println("✅ Cliente atualizado.");
    }

    private static void deletarVeiculo() {
        listarVeiculos();
        if (service.getVeiculos().isEmpty()) return;
        System.out.print("Índice do veículo a deletar: ");
        int i = Integer.parseInt(sc.nextLine());
        service.removerVeiculo(i);
        System.out.println("🗑️ Veículo removido.");
    }

    private static void deletarCliente() {
        listarClientes();
        if (service.getClientes().isEmpty()) return;
        System.out.print("Índice do cliente a deletar: ");
        int i = Integer.parseInt(sc.nextLine());
        service.removerCliente(i);
        System.out.println("🗑️ Cliente removido.");
    }

    private static void listarVeiculos() {
        List<Veiculo> lista = service.getVeiculos();
        if (lista.isEmpty()) {
            System.out.println("(nenhum veículo cadastrado)");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] " + lista.get(i).exibirInfo());
        }
    }

    private static void listarClientes() {
        List<Cliente> lista = service.getClientes();
        if (lista.isEmpty()) {
            System.out.println("(nenhum cliente cadastrado)");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] " + lista.get(i).exibirInfo());
        }
    }

    private static void realizarVenda() {
        listarClientes();
        if (service.getClientes().isEmpty()) return;
        System.out.print("Índice do cliente: ");
        int ic = Integer.parseInt(sc.nextLine());

        listarVeiculos();
        if (service.getVeiculos().isEmpty()) return;
        System.out.print("Índice do veículo: ");
        int iv = Integer.parseInt(sc.nextLine());

        service.realizarVenda(ic, iv);
        System.out.println("✅ Venda registrada!");
    }

    private static void historicoVendas() {
        if (service.getVendas().isEmpty()) {
            System.out.println("(nenhuma venda registrada)");
            return;
        }
        for (Venda v : service.getVendas()) {
            System.out.println(v.exibirInfo());
            System.out.println("---");
        }
    }
}
