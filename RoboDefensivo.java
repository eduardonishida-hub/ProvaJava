public class RoboDefensivo extends Robo {
    public RoboDefensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    @Override
    public String getTipo() {
        return "Defensivo";
    }

    @Override
    public int ajustarDanoRecebido(int dano) {
        int reduzido = dano - 4;
        if (reduzido < 3) {
            reduzido = 3;
        }
        return reduzido;
    }
}