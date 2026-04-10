public class Emprestimo {
    private int id;
    private Usuario usuario;
    private Livro livro;
    private String dataEmprestimo;
    private String dataDevolucao;

    public Emprestimo(int id, Usuario usuario, Livro livro, String dataEmp, String dataDev) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = dataEmp;
        this.dataDevolucao = dataDev;
    }

    public void mostrarDetalhes() {
        System.out.println("ID Empréstimo: " + id);
        System.out.println("Livro: " + livro.getTitulo());
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Data saída: " + dataEmprestimo);
        System.out.println("Data devolução: " + dataDevolucao);
        System.out.println("*A DEVOLUÇÃO DEVE ACONTECER DENTRO DO PRAZO ESTABELECIDO, CASO CONTRÁRIO SERÁ COBRADO UMA MULTA*");
    }
}