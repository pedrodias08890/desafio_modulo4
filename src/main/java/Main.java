public class Main {
    public static void main(String[] args) {
        Autor autor = new Autor(1, "Suzanne Collins", "Americana");

        Livro livro = new Livro(10, "Jogos Vorazes", "123-ABC", 2008, 5, autor);

        Usuario usuario = new Usuario(1, "Pedro Augusto", "pedroa@gmail.com", "Estudante");

        Emprestimo emp = new Emprestimo(1, usuario, livro, "14/09/2008", "21/09/2008");

        System.out.println(" DADOS DO EMPRÉSTIMO ");
        emp.mostrarDetalhes();
    }
}