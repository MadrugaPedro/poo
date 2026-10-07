public class Jogador extends ProfissionalFutebol {
    private String posicao;
    private boolean lesionado;
    
    // Membro de classe (static) auxiliar para a Regra 4
    private static final double TETO_SALARIAL_BASE = 10000.0;

    public Jogador(String nome, int idade, Contrato contrato, String posicao, boolean lesionado) {
        super(nome, idade, contrato);
        
        // Regra de Negócio 4: Teto salarial para jogadores da base (< 20 anos)
        if (idade < 20 && contrato.getSalarioBase() > TETO_SALARIAL_BASE) {
            throw new IllegalArgumentException("Erro (Regra 4): Jogadores da base não podem ter salário base acima de R$ " + TETO_SALARIAL_BASE);
        }
        
        this.posicao = posicao;
        this.lesionado = lesionado;
    }

    // Regra de Negócio 5: Proteção da posição de goleiro
    public void setPosicao(String novaPosicao) {
        if (this.posicao.equalsIgnoreCase("Goleiro") && !novaPosicao.equalsIgnoreCase("Goleiro")) {
            throw new IllegalStateException("Erro (Regra 5): Não é permitido alterar a posição de um Goleiro de ofício para a linha.");
        }
        this.posicao = novaPosicao;
    }

    public boolean isLesionado() {
        return lesionado;
    }

    @Override
    public double calcularRemuneracaoMensal() {
        // Especialização: Jogador recebe 20% a mais do salário base como direitos de imagem
        return getContrato().getSalarioBase() * 1.20;
    }

    @Override
    public String toString() {
        // Uso de Operador Condicional ?: exigido no controle de fluxo
        String statusMedico = lesionado ? "Departamento Médico" : "Apto para Jogo";
        return String.format("Jogador: %s | Idade: %d | Posição: %s | Status: %s", 
                             getNome(), getIdade(), posicao, statusMedico);
    }
}