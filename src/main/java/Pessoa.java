public class Pessoa {
    private int id;
    private String nome;

    public Pessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    public String getNome() { return nome; }
    public int getId() { return id; }
}