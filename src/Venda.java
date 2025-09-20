public class Venda {
    public Veiculo veiculo;
    public Cliente cliente;
    public String dataVenda;
    public double valorVenda;
    public String formaPagamento;

    public Venda(Veiculo veiculo, Cliente cliente, String dataVenda, double valorVenda, String formaPagamento){
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.dataVenda = dataVenda;
        this.valorVenda = valorVenda;
        this.formaPagamento = formaPagamento;
    }

    @Override
    public String toString() {
        return String.format("<\nVenda:\n veiculo=%s\n cliente=%s\n data da venda=%s\n valor da venda=(%.2f)\n forma de pagamento=%s\n>",
                this.veiculo,this.cliente,this.dataVenda,this.valorVenda,this.formaPagamento
        );
    }
}
