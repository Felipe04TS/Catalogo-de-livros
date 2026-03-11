//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        @Entity
        @Table(name = "livros")
        public class Livro {
            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long id;
            private String titulo;
            private String autor;
            private Double preco;

            // Construtores, Getters e Setters
            public Livro() {}
            public Livro(DadosCadastroLivro dados) {
                this.titulo = dados.titulo();
                this.autor = dados.autor();
                this.preco = dados.preco();
            }
        }

    }
}