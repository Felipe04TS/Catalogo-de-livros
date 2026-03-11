@RestController
    @RequestMapping("/livros")
    public class LivroController {

        @Autowired
        private Paginacao.LivroService service;

        @PostMapping
        public ResponseEntity cadastrar(@RequestBody @Valid Cadastro_de_livros.DadosCadastroLivro dados) {
            service.salvar(dados);
            return ResponseEntity.status(201).build();
        }

        @GetMapping
        public ResponseEntity<Page<Cadastro_de_livros.DadosListagemLivro>> listar(Pageable paginacao) {
            var lista = service.listar(paginacao);
            return ResponseEntity.ok(lista);
        }
}
