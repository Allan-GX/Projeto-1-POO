import java.util.ArrayList;

public class Concessionaria {
    public String nome;
    public ArrayList<Veiculo> veiculos;
    public ArrayList<Cliente> clientes;
    public ArrayList<Venda> vendas;
    public int totalVeiculos;
    public int totalClientes;
    public int totalVendas;

    public Concessionaria(String nome){
        this.nome = nome;
        this.veiculos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.vendas = new ArrayList<>();
    }

    public boolean adicionarVeiculo(Veiculo veiculo){

        for (int i = 0; i<totalVeiculos; i++){
            if (this.veiculos.get(i).placa.equals(veiculo.placa)){
                return false;
            }
        }

        boolean dadoInserido = this.veiculos.add(veiculo);
        if (dadoInserido){
            this.totalVeiculos++;
        }

        return dadoInserido;

    }

    public boolean removerVeiculo(String placa){

        for (int i = 0; i<totalVeiculos; i++){
            if (this.veiculos.get(i).placa.equals(placa)){
                Veiculo veiculoBuscado = this.veiculos.get(i);
                this.veiculos.remove(veiculoBuscado);
                this.totalVeiculos--;
                return true;
            }
        }
        return false;
    }

    public ArrayList<Veiculo> buscarVeiculoPorMarca(String marca){

        ArrayList<Veiculo> veiculosBuscado = new ArrayList<>();
        for (int i = 0; i < totalVeiculos; i++){
            if (this.veiculos.get(i).marca.toLowerCase().contains(marca.toLowerCase())){
            Veiculo veiculo = this.veiculos.get(i);
            veiculosBuscado.add(veiculo);
            }
        }
    return veiculosBuscado;
    }

    public ArrayList<Veiculo> buscarVeiculoPorModelo(String modelo){

        ArrayList<Veiculo> veiculosBuscado = new ArrayList<>();
        for (int i = 0; i < totalVeiculos; i++){
            if (this.veiculos.get(i).modelo.toLowerCase().contains(modelo.toLowerCase())){
                Veiculo veiculo = this.veiculos.get(i);
                veiculosBuscado.add(veiculo);
            }
        }
        return veiculosBuscado;
    }

    public boolean cadastrarCliente(Cliente cliente){

        for (int i = 0; i<totalClientes; i++){
            if (this.clientes.get(i).id == (cliente.id)){
                return false;
            }
        }
        boolean cadastroCliente = this.clientes.add(cliente);
        if (cadastroCliente){
            this.totalClientes++;
        }
        return cadastroCliente;
    }

    public boolean removerCliente(int id){

        for (int i = 0; i<totalClientes; i++){
            if (this.clientes.get(i).id == id){
                Cliente clienteBuscado = this.clientes.get(i);
                this.clientes.remove(clienteBuscado);
                this.totalClientes--;
                return true;
            }
        }
        return false;
    }

    public boolean realizarVenda(String placa, int idCliente, String dataVenda, String formaPagamento, double valor){

        Veiculo veiculo = null;
        for (int i = 0; i<totalVeiculos;i++){
            if(this.veiculos.get(i).placa.equals(placa)){
                this.veiculos.get(i).disponivel = false;
                veiculo = this.veiculos.get(i);
                break;
            }
        }

        Cliente cliente = null;
        for (int i = 0; i<totalClientes;i++){
            if (this.clientes.get(i).id == idCliente){
                cliente = this.clientes.get(i);
                break;
            }
        }

        if (veiculo == null || cliente == null){
            return false;
        }

        Venda venda = new Venda(veiculo,cliente,dataVenda,valor,formaPagamento);

        boolean statusVenda = this.vendas.add(venda);
        if (statusVenda){
            totalVendas++;
        }

        return statusVenda;
    }

    public ArrayList<Veiculo> listarVeiculosDisponiveis(){
        ArrayList<Veiculo> veiculosDiponiveis = new ArrayList<>();
        for (int i = 0; i<totalVeiculos;i++){
            if (this.veiculos.get(i).disponivel){
                Veiculo veiculo = this.veiculos.get(i);
                veiculosDiponiveis.add(veiculo);
            }
        }
        return veiculosDiponiveis;
    }

    public ArrayList<Venda> listarVendasRealizadas(){
        ArrayList<Venda> vendasRealizadas = new ArrayList<>();
        for (int i = 0; i<totalVendas;i++){
            Venda venda = this.vendas.get(i);
            vendasRealizadas.add(venda);

        }
        return vendasRealizadas;
    }

    @Override
    public String toString() {
        return String.format("<\nConcessionaria:\n Total de vendas=%d\n Total de Clientes=%d\n>",
                this.totalVendas,this.totalClientes
        );
    }
}
