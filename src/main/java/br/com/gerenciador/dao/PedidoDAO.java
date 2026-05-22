package br.com.gerenciador.dao;

import br.com.gerenciador.config.ConnectionFactory;
import br.com.gerenciador.model.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PedidoDAO {
    public void criar(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedidos (cliente_id, descricao, valor, status) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, pedido.getClienteId());
            ps.setString(2, pedido.getDescricao());
            ps.setDouble(3, pedido.getValor());
            ps.setString(4, pedido.getStatus());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) pedido.setId(rs.getInt(1));
            }
        }
    }

    public List<Pedido> listarTodos() throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = """
                SELECT p.id, p.cliente_id, c.nome AS nome_cliente, p.descricao, p.valor, p.status
                FROM pedidos p
                INNER JOIN clientes c ON c.id = p.cliente_id
                ORDER BY p.id
                """;
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) pedidos.add(mapear(rs));
        }
        return pedidos;
    }

    public Optional<Pedido> buscarPorId(int id) throws SQLException {
        String sql = """
                SELECT p.id, p.cliente_id, c.nome AS nome_cliente, p.descricao, p.valor, p.status
                FROM pedidos p
                INNER JOIN clientes c ON c.id = p.cliente_id
                WHERE p.id = ?
                """;
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapear(rs));
            }
        }
        return Optional.empty();
    }

    public boolean atualizar(Pedido pedido) throws SQLException {
        String sql = "UPDATE pedidos SET cliente_id = ?, descricao = ?, valor = ?, status = ? WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, pedido.getClienteId());
            ps.setString(2, pedido.getDescricao());
            ps.setDouble(3, pedido.getValor());
            ps.setString(4, pedido.getStatus());
            ps.setInt(5, pedido.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM pedidos WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Pedido mapear(ResultSet rs) throws SQLException {
        return new Pedido(
                rs.getInt("id"),
                rs.getInt("cliente_id"),
                rs.getString("nome_cliente"),
                rs.getString("descricao"),
                rs.getDouble("valor"),
                rs.getString("status")
        );
    }
}
