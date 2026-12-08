# ProvaJava
1. Encapsulamento:

Todos os atributos de Robo são private. Ninguém de fora altera energia, pontos ou vitórias diretamente. Só dá para mudar o estado por métodos que têm regras próprias:
receberDano() impede a energia de ficar negativa.
registrarVitoria(), registrarDerrota() e registrarEmpate() atualizam pontos e combates de forma coordenada.
recuperarEnergia() valida tudo antes de mudar algo: múltiplo de 10, pontos suficientes e energia máxima de 100.
O construtor lança IllegalArgumentException se ataque, defesa, nome ou código forem inválidos. Um robô inválido nunca chega a existir.
O RoboDAO também respeita isso. Para gravar, ele só lê os dados pelos getters (getEnergiaAtual(), getPontos() etc.). Para carregar, passa tudo pelo construtor, que revalida os valores.

2. Reconstrução das subclasses:

O banco não guarda objetos Java, só colunas. Por isso a tabela tem a coluna tipo (Ofensivo, Defensivo ou Equilibrado), e o método getTipo() de cada subclasse é o que grava esse valor.
Ao ler do banco, o reconstruir() faz um switch sobre o tipo e chama o construtor da subclasse certa. Esses construtores usam o segundo construtor de Robo, que recebe energia, vitórias, derrotas e os demais valores já gravados.
O comportamento diferente fica nas subclasses, por polimorfismo:
RoboOfensivo sobrescreve getBonusAtaque() e dá +5 de ataque.
RoboDefensivo sobrescreve ajustarDanoRecebido() e reduz o dano em 3, com mínimo de 2.
RoboEquilibrado não sobrescreve nada e usa o comportamento padrão.
Por isso o Combate nunca precisa perguntar o tipo do robô. Ele chama calcularDano() e cada objeto já sabe o que fazer. O comentário no código diz o mesmo: o tipo só é decidido na reconstrução, não no cálculo do dano.

3. Consistência entre objetos e banco:

A lista ArrayList<Robo> na memória é uma cópia de trabalho do banco, e o código a mantém igual a ele de três formas:
Grava antes de confirmar na lista. No cadastrar, o dao.inserir(novo) vem antes do robos.add(novo). Se o banco recusar, o robô não entra na lista. A exclusão segue a mesma ordem: dao.excluir() e depois robos.remove().
Transação no combate. Um combate muda dois robôs ao mesmo tempo. O atualizarDois() desliga o auto-commit, faz os dois UPDATEs e só então chama commit(). Se algum falhar, chama rollback(). Ou os dois robôs são salvos, ou nenhum.
Recarregar após falha. O combate já alterou os objetos na memória antes de gravar. Se a gravação falha, Torneio.recarregar() limpa a lista e lê tudo de novo do banco, desfazendo as mudanças em memória. O mesmo vale para a recuperação de energia e para a folga.
Há ainda uma segunda camada de proteção. A tabela tem CHECKs (ataque entre 10 e 30, energia entre 0 e 100, tipo só nos três valores válidos etc.), então mesmo um erro no Java não consegue gravar dados inválidos.