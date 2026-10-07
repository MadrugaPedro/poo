public abstract class ProfissionalFutebol {
    private String nome;
    private int idade;
    private Contrato contrato; // Composição

    public ProfissionalFutebol(String nome, int idade, Contrato contrato) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do profissional não pode ser vazio.");
        }
        if (idade < 15) {
            throw new IllegalArgumentException("Idade mínima permitida no clube é 15 anos.");
        }
        this.nome = nome;
        this.idade = idade;
        this.contrato = contrato;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public Contrato getContrato() {
        return contrato;
    }

    // Método que será sobrescrito pelas subclasses (Polimorfismo)
    public abstract double calcularRemuneracaoMensal();
}