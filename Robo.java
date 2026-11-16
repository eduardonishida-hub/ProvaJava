public abstract class Robo {
    private int codigo;
    private String nome;
    private int ataque;
    private int defesa;
    private int energiaAtual;
    private int vitorias;
    private int derrotas;
    private int pontos;
    private int totalCombates;

    public Robo(int codigo, String nome, int ataque, int defesa) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Código deve ser positivo.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (ataque < 10 || ataque > 30) {
            throw new IllegalArgumentException("Ataque deve estar entre 10 e 30.");
        }
        if (defesa < 0 || defesa > 20) {
            throw new IllegalArgumentException("Defesa deve estar entre 0 e 20.");
        }
        this.codigo = codigo;
        this.nome = nome.trim();
        this.ataque = ataque;
        this.defesa = defesa;
        this.energiaAtual = 100;
        this.vitorias = 0;
        this.derrotas = 0;
        this.pontos = 0;
        this.totalCombates = 0;
    }