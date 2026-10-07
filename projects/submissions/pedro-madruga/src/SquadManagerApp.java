public class SquadManagerApp {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("  SQUAD MANAGER - INICIANDO SISTEMA");
        System.out.println("=========================================\n");

        Clube barcelona = new Clube();

        System.out.println(">>> CASOS VÁLIDOS (CADASTROS CORRETOS) <<<");
        
        ComissaoTecnica tecnico = new ComissaoTecnica("Hansi Flick", 58, new Contrato(100000, 24), "Treinador", "PRO");
        Jogador j1 = new Jogador("Lewandowski", 35, new Contrato(200000, 12), "Atacante", false);
        Jogador j2 = new Jogador("Gavi", 19, new Contrato(9000, 48), "Meio-Campo", true); // Lesionado
        Jogador j3 = new Jogador("Joan Garcia", 25, new Contrato(150000, 36), "Goleiro", false);

        barcelona.cadastrarProfissional(tecnico);
        barcelona.cadastrarProfissional(j1);
        barcelona.cadastrarProfissional(j2);
        barcelona.cadastrarProfissional(j3);
        System.out.println("4 profissionais cadastrados com sucesso!\n");


        System.out.println(">>> DEMONSTRAÇÃO DE REGRAS E CENÁRIOS INVÁLIDOS <<<");

        // Testando Regra 1: Tentar convocar lesionado
        barcelona.convocarParaPartida(j2);

        // Testando Regra 3: Treinador sem licença PRO
        try {
            ComissaoTecnica auxiliarErro = new ComissaoTecnica("Iniciante", 30, new Contrato(5000, 12), "Treinador", "Licença B");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Testando Regra 4: Base (< 20) estourando teto de 10.000
        try {
            Jogador lamineErro = new Jogador("Lamine Yamal", 16, new Contrato(50000, 60), "Atacante", false);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Testando Regra 5: Mudar posição do goleiro
        try {
            j3.setPosicao("Zagueiro");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        
        System.out.println("\n>>> DEMONSTRAÇÃO DO CASO DE FRONTEIRA (REGRA 2 - LIMITE DE ATLETAS) <<<");
        System.out.println("Preenchendo a convocação com jogadores da base para atingir o limite de " + Clube.LIMITE_CONVOCADOS + "...");
        
        // Usando do-while para preencher rapidamente até o limite e cumprir o requisito de laço
        int contadorSimulacao = 0;
        do {
            Jogador base = new Jogador("Atleta Base " + contadorSimulacao, 18, new Contrato(2000, 12), "Defensor", false);
            barcelona.convocarParaPartida(base);
            contadorSimulacao++;
        } while (contadorSimulacao < Clube.LIMITE_CONVOCADOS);

        System.out.println("\nTentando convocar o " + (Clube.LIMITE_CONVOCADOS + 1) + "º jogador (Estouro do Limite):");
        barcelona.convocarParaPartida(j1); // Lewandowski tenta entrar, mas a lista fechou


        System.out.println("\n>>> POLIMORFISMO E PROCESSAMENTO (FILTROS E TOTALIZAÇÃO) <<<");
        barcelona.listarElencoApto();
        barcelona.gerarRelatorioFolhaSalarial();
    }
}