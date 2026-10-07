Nome e Descrição do Domínio:

SquadManager - Um sistema de gestão de elenco para um clube de futebol. A aplicação gerencia os profissionais do departamento de futebol, controlando contratos, condições físicas dos atletas e a montagem das convocações para os jogos.

Três Casos de Uso:

    1. Cadastrar novos profissionais no clube (Jogadores e membros da Comissão Técnica).

    2. Relacionar (convocar) jogadores disponíveis para uma partida.

    3. Listar o elenco ativo e gerar o relatório consolidado da folha salarial mensal.

Cinco Regras de Negócio:

    1. Um jogador não pode ser convocado para uma partida se o seu status médico constar como "lesionado".

    2. O número de jogadores relacionados para uma partida não pode ultrapassar o limite máximo de 23 atletas.

    3. O cadastro de um Treinador Principal exige que ele possua uma licença do tipo "PRO" (ex: Licença UEFA Pro).

    4. Jogadores da categoria de base (idade inferior a 20 anos) possuem um teto salarial que não pode ser excedido no momento da assinatura do contrato.

    5. Não é possível alterar a posição de origem de um Goleiro para um jogador de linha após o registro do seu contrato.