public class ComissaoTecnica extends ProfissionalFutebol {
    private String cargo;
    private String licenca;

    public ComissaoTecnica(String nome, int idade, Contrato contrato, String cargo, String licenca) {
        super(nome, idade, contrato);
        
        // Regra de Negócio 3: Treinador Principal exige licença PRO
        if (cargo.equalsIgnoreCase("Treinador") && !licenca.equalsIgnoreCase("PRO")) {
            throw new IllegalArgumentException("Erro (Regra 3): O Treinador principal deve obrigatoriamente possuir licença PRO.");
        }
        
        this.cargo = cargo;
        this.licenca = licenca;
    }

    @Override
    public double calcularRemuneracaoMensal() {
        double bonusCargo;
        // Uso de estrutura de seleção switch (Requisito)
        switch (cargo.toUpperCase()) {
            case "TREINADOR":
                bonusCargo = 5000.0;
                break;
            case "AUXILIAR":
                bonusCargo = 2500.0;
                break;
            case "PREPARADOR":
                bonusCargo = 1500.0;
                break;
            default:
                bonusCargo = 0.0;
                break;
        }
        return getContrato().getSalarioBase() + bonusCargo;
    }

    @Override
    public String toString() {
        return String.format("Comissão: %s | Cargo: %s | Licença: %s", getNome(), cargo, licenca);
    }
}