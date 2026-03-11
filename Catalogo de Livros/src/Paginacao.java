public class Paginacao {
    @Service
    public class LivroService {
        @Autowired
        private LivroRepository repository;

        @Transactional
        public void salvar(DadosCadastroLivro dados) {
            repository.save(new Livro(dados));
        }

        public Page<DadosListagemLivro> listar(Pageable paginacao) {
            return repository.findAll(paginacao).map(DadosListagemLivro::new);
        }
    }

}
