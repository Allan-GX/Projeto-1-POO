public class Cliente {
    public String nome;
    public int id;
    public String telefone;
    public String email;

    public Cliente(String nome, int id, String telefone, String email){
        this.nome = nome;
        this.id = id;
        this.telefone = telefone;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("<\nCliente:\n nome=%s>\n ID=%d\n telefone=%s\n email=%s\n>",
                this.nome,this.id,this.telefone,this.email
        );
    }
}
