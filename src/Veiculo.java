public class Veiculo {
    public String marca;
    public String modelo;
    public String placa;
    public int ano;
    public boolean disponivel;
    public double preco;

    public Veiculo(String marca, String modelo, String placa, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.preco = preco;
        this.disponivel = true;
    }

    public void mudarDisponibilidade(boolean disponibilidade){
        this.disponivel = disponibilidade;
    }

    @Override
    public String toString() {
        return String.format("<\nVeiculo:\n marca=%s\n modelo=%s\n placa=(%s)\n ano=%d\n preço=%.2f\n está disponivel? = %b\n>",
                this.marca,this.modelo,this.placa,this.ano,this.preco,this.disponivel
        );
    }
}