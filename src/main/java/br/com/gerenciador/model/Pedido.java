package br.com.gerenciador.model;

public class Pedido {
    private int id;
    private int clienteId;
    private String nomeCliente;
    private String descricao;
    private double valor;
    private String status;

    public Pedido() {}

    public Pedido(int id, int clienteId, String nomeCliente, String descricao, double valor, String status) {
        this.id = id;
        this.clienteId = clienteId;
        this.nomeCliente = nomeCliente;
        this.descricao = descricao;
        this.valor = valor;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "ID: " + id + " | Cliente: " + nomeCliente + " (ID " + clienteId + ") | Descrição: "
                + descricao + " | Valor: R$ " + valor + " | Status: " + status;
    }
}
