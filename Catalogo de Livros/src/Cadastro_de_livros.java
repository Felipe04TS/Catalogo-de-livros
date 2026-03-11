public class Cadastro_de_livros {
    public record DadosCadastroLivro(
            @NotBlank String titulo,
            @NotBlank String autor,
            @NotNull @Positive Double preco
    ) {}

    public record DadosListagemLivro(Long id, String titulo, String autor) {
        public DadosListagemLivro(Livro livro) {
            this(livro.getId(), livro.getTitulo(), livro.getAutor());
        }
    }

}
