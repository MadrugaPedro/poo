public class Clube {
    // Array de objetos de domínio tipado pela superclasse (Requisito)
    private ProfissionalFutebol[] elenco;
    private int quantidadeElenco;

    private Jogador[] relacionadosParaPartida;
    
    // Uso de membro de classe estático com finalidade coerente (Requisito - Regra 2)
    public static final int LIMITE_CONVOCADOS = 23;
    private static int totalConvocados = 0;

    public Clube() {
        this.elenco = new ProfissionalFutebol[50];
        this.relacionadosParaPartida = new Jogador[LIMITE_CONVOCADOS];
        this.quantidadeElenco = 0;
    }

    public void cadastrarProfissional(ProfissionalFutebol profissional) {
        if (quantidadeElenco < elenco.length) {
            elenco[quantidadeElenco] = profissional;
            quantidadeElenco++;
        } else {
            System.out.println("Erro: Capacidade máxima do elenco atingida.");
        }
    }

    public void convocarParaPartida(Jogador j) {
        // Regra de Negócio 1: Lesionados são vetados
        if (j.isLesionado()) {
            System.out.println("Erro (Regra 1): " + j.getNome() + " não pode ser convocado por estar lesionado.");
            return; // Interrompe o fluxo
        }
        
        // Regra de Negócio 2: Limite máximo de jogadores
        if (totalConvocados >= LIMITE_CONVOCADOS) {
            System.out.println("Erro (Regra 2): Limite de " + LIMITE_CONVOCADOS + " convocados atingido. Restrição em: " + j.getNome());
            return; // Interrompe o fluxo
        }

        relacionadosParaPartida[totalConvocados] = j;
        totalConvocados++;
        System.out.println("Sucesso: " + j.getNome() + " foi relacionado para o jogo!");
    }

    // Filtro utilizando While (Requisito)
    public void listarElencoApto() {
        System.out.println("\n--- LISTA DE JOGADORES APTOS (DEPARTAMENTO MÉDICO VAZIO) ---");
        int index = 0;
        while (index < quantidadeElenco) {
            ProfissionalFutebol p = elenco[index];
            if (p instanceof Jogador) {
                Jogador j = (Jogador) p;
                if (!j.isLesionado()) {
                    System.out.println(j.toString());
                }
            }
            index++;
        }
    }

    // Consolidação de dados percorrendo Array da superclasse e executando método sobrescrito (Requisito)
    public void gerarRelatorioFolhaSalarial() {
        double custoTotal = 0.0;
        System.out.println("\n--- RELATÓRIO DE FOLHA SALARIAL (BASE + BÔNUS) ---");
        
        // Uso de estrutura for
        for (int i = 0; i < quantidadeElenco; i++) {
            ProfissionalFutebol p = elenco[i];
            
            // Chamada polimórfica: Java decide em tempo de execução qual método calcularRemuneracaoMensal() chamar!
            double remuneracao = p.calcularRemuneracaoMensal();
            custoTotal += remuneracao;
            
            System.out.println(p.getNome() + " - R$ " + String.format("%.2f", remuneracao));
        }
        System.out.println("CUSTO MENSAL TOTAL DO ELENCO: R$ " + String.format("%.2f", custoTotal));
    }
}