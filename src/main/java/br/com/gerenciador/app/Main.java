package br.com.gerenciador.app;

import br.com.gerenciador.config.CriarDB;
import br.com.gerenciador.dao.ClienteDAO;
import br.com.gerenciador.dao.PedidoDAO;
import br.com.gerenciador.model.Cliente;
import br.com.gerenciador.model.Endereco;
import br.com.gerenciador.model.Pedido;
import br.com.gerenciador.service.ViaCepService;
import br.com.gerenciador.util.InputUtil;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ClienteDAO clienteDAO = new ClienteDAO();
    private static final PedidoDAO pedidoDAO = new PedidoDAO();
    private static final ViaCepService viaCepService = new ViaCepService();

    public static void main(String[] args) {
        try {
            CriarDB.iniciar();
            menuPrincipal();
        } catch (RuntimeException e) {
            System.out.println("Erro ao iniciar o sistema: " + e.getMessage());
        }
    }

    private static void menuPrincipal() {
        int opcao;
        do {
            System.out.println("\n===== CRUD em AÇÃO =====");
            System.out.println("1 - Gerenciar clientes");
            System.out.println("2 - Gerenciar pedidos");
            System.out.println("0 - Sair");
            opcao = InputUtil.lerInteiro(scanner, "Escolha: ");

            switch (opcao) {
                case 1 -> menuClientes();
                case 2 -> menuPedidos();
                case 0 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void menuClientes() {
        int opcao;
        do {
            System.out.println("\n--- Clientes ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente por ID");
            System.out.println("4 - Atualizar cliente");
            System.out.println("5 - Deletar cliente");
            System.out.println("0 - Voltar");
            opcao = InputUtil.lerInteiro(scanner, "Escolha: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarCliente();
                    case 2 -> listarClientes();
                    case 3 -> buscarCliente();
                    case 4 -> atualizarCliente();
                    case 5 -> deletarCliente();
                    case 0 -> {}
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void menuPedidos() {
        int opcao;
        do {
            System.out.println("\n--- Pedidos ---");
            System.out.println("1 - Cadastrar pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Buscar pedido por ID");
            System.out.println("4 - Atualizar pedido");
            System.out.println("5 - Deletar pedido");
            System.out.println("0 - Voltar");
            opcao = InputUtil.lerInteiro(scanner, "Escolha: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarPedido();
                    case 2 -> listarPedidos();
                    case 3 -> buscarPedido();
                    case 4 -> atualizarPedido();
                    case 5 -> deletarPedido();
                    case 0 -> {}
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrarCliente() throws Exception {
        Cliente cliente = lerDadosCliente(0);
        clienteDAO.criar(cliente);
        System.out.println("Cliente cadastrado com ID: " + cliente.getId());
    }

    private static void listarClientes() throws SQLException {
        List<Cliente> clientes = clienteDAO.listarTodos();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        clientes.forEach(System.out::println);
    }

    private static void buscarCliente() throws SQLException {
        int id = InputUtil.lerInteiro(scanner, "ID do cliente: ");
        Optional<Cliente> cliente = clienteDAO.buscarPorId(id);
        System.out.println(cliente.map(Object::toString).orElse("Cliente não encontrado."));
    }

    private static void atualizarCliente() throws Exception {
        int id = InputUtil.lerInteiro(scanner, "ID do cliente que deseja atualizar: ");
        if (clienteDAO.buscarPorId(id).isEmpty()) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        Cliente cliente = lerDadosCliente(id);
        if (clienteDAO.atualizar(cliente)) System.out.println("Cliente atualizado com sucesso.");
    }

    private static void deletarCliente() throws SQLException {
        int id = InputUtil.lerInteiro(scanner, "ID do cliente que deseja deletar: ");
        System.out.print("Confirma a exclusão? Pedidos desse cliente também serão apagados. (s/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
            System.out.println(clienteDAO.deletar(id) ? "Cliente deletado." : "Cliente não encontrado.");
        } else {
            System.out.println("Operação cancelada.");
        }
    }

    private static Cliente lerDadosCliente(int id) throws Exception {
        String nome = InputUtil.lerTextoObrigatorio(scanner, "Nome: ");
        String email = InputUtil.lerTextoObrigatorio(scanner, "Email: ");
        String telefone = InputUtil.lerTelefone(scanner, "Telefone: ");
        String cep = InputUtil.lerTextoObrigatorio(scanner, "CEP: ");
        Endereco endereco = viaCepService.buscarEndereco(cep);
        System.out.println("Endereço encontrado: " + endereco.getLogradouro() + ", " + endereco.getBairro()
                + ", " + endereco.getCidade() + "-" + endereco.getUf());
        return new Cliente(id, nome, email, telefone, endereco.getCep(), endereco.getLogradouro(),
                endereco.getBairro(), endereco.getCidade(), endereco.getUf());
    }

    private static void cadastrarPedido() throws SQLException {
        Pedido pedido = lerDadosPedido(0);
        pedidoDAO.criar(pedido);
        System.out.println("Pedido cadastrado com ID: " + pedido.getId());
    }

    private static void listarPedidos() throws SQLException {
        List<Pedido> pedidos = pedidoDAO.listarTodos();
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }
        pedidos.forEach(System.out::println);
    }

    private static void buscarPedido() throws SQLException {
        int id = InputUtil.lerInteiro(scanner, "ID do pedido: ");
        Optional<Pedido> pedido = pedidoDAO.buscarPorId(id);
        System.out.println(pedido.map(Object::toString).orElse("Pedido não encontrado."));
    }

    private static void atualizarPedido() throws SQLException {
        int id = InputUtil.lerInteiro(scanner, "ID do pedido que deseja atualizar: ");
        if (pedidoDAO.buscarPorId(id).isEmpty()) {
            System.out.println("Pedido não encontrado.");
            return;
        }
        Pedido pedido = lerDadosPedido(id);
        if (pedidoDAO.atualizar(pedido)) System.out.println("Pedido atualizado com sucesso.");
    }

    private static void deletarPedido() throws SQLException {
        int id = InputUtil.lerInteiro(scanner, "ID do pedido que deseja deletar: ");
        System.out.print("Confirma a exclusão? (s/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
            System.out.println(pedidoDAO.deletar(id) ? "Pedido deletado." : "Pedido não encontrado.");
        } else {
            System.out.println("Operação cancelada.");
        }
    }

    private static Pedido lerDadosPedido(int id) throws SQLException {
        listarClientes();
        int clienteId = InputUtil.lerInteiro(scanner, "ID do cliente dono do pedido: ");
        if (clienteDAO.buscarPorId(clienteId).isEmpty()) {
            throw new IllegalArgumentException("Cliente não existe. Cadastre o cliente primeiro.");
        }
        String descricao = InputUtil.lerTextoObrigatorio(scanner, "Descrição do pedido: ");
        double valor = InputUtil.lerDecimalPositivo(scanner, "Valor: R$ ");
        String status = InputUtil.lerStatus(scanner, "Status (1-PENDENTE, 2-PAGO, 3-CANCELADO) escolha: ");
        return new Pedido(id, clienteId, null, descricao, valor, status);
    }
}
