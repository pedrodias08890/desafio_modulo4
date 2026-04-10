public class Livro {
    private int id;
    private String titulo;
    private String isbn;
    private int anoPublicacao;
    private int quantDisponivel;
    private Autor autor;

    public Livro(int id, String titulo, String isbn, int anoPublicacao, int qtd, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantDisponivel = qtd;
        this.autor = autor;
    }
    public String getTitulo() { return titulo; }
}