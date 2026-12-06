BOX IS MAGIC: Projeto de Programacao Orientada aos Objetos 2026/2027
====================================================================

Grupo
-----
- João Afonso Fernandes de Oliveira Fresco 133237
- Luís Cláudio dos Santos Fernandes 131054

Como executar
-------------
- Classe principal: pt.iscte.poo.game.Main
- O jogo comeca sempre no nivel 0 (rooms/room0.txt) e passa ao nivel seguinte
  quando existir o ficheiro roomN.txt seguinte. Ao ganhar o ultimo nivel
  aparece a mensagem de fim de jogo e a tabela de highscores.
- Os ficheiros de nivel estao em rooms/ e as imagens em images/.
- As pontuacoes ficam em score/highscores.txt (a pasta e criada se nao existir).

Controlos
---------
- Setas: movem a Baba (empurra o que estiver a frente).
- R: reinicia o nivel atual.

Regras implementadas
--------------------
- Baba: move-se na horizontal e na vertical, empurra varios objetos moveis em
  cadeia, nao atravessa Wall, atravessa CrackedWall. Morre ao entrar num Hole
  aberto ou ao ser atingida por uma explosao. A morte reinicia o nivel.
- Rock: pode ser empurrada nas quatro direcoes.
- Flag: movel (so indiretamente, nunca diretamente pela Baba). Chegar a Flag
  passa de nivel.
- Wall / CrackedWall: estaticas; a Wall e intransponivel, a CrackedWall e transponivel.
- Hole: transponivel, mas mata a Baba e faz desaparecer os restantes objetos que
  la fiquem. Uma Box "tapa" o buraco (a partir dai todos podem passar) e a Box
  tapada deixa de poder ser empurrada.
- Bomb: o rastilho so acende quando a Baba a empurra diretamente (se for
  empurrada por outro objeto nao acende). Explode ao fim de 10 ticks e remove
  tudo o que estiver nas 8 posicoes adjacentes (Wall passa a CrackedWall; o
  buraco e o chao nao sao afetados). Se a Baba estiver na area, morre. Enquanto o
  rastilho arde a bomba continua a poder ser empurrada.
- Palavras: Box, Is, Win, Move, Stop. As frases BOX IS WIN / MOVE / STOP so sao
  validas da esquerda para a direita ou de cima para baixo e ficam ativas
  enquanto a sequencia nao for interrompida. Um mesmo Is pode formar uma frase
  horizontal e outra vertical. As palavras sao intransponiveis, podem ser
  empurradas, mas nao e possivel empurrar varias palavras seguidas.
  - Sem regras, a Box e transponivel.
  - BOX IS WIN: chegar a uma Box passa de nivel.
  - BOX IS MOVE: a Box pode ser empurrada.
  - BOX IS STOP: a Box e intransponivel.
  - Regras contraditorias (STOP + MOVE, ou MOVE + WIN) reiniciam o nivel.
- Barra de estado: mostra o identificador do jogo, o nivel, os movimentos do
  nivel, o total de movimentos e o numero de reinicios.

Elementos extra
---------------
- Ghost: personagem nao jogavel que se move na direcao oposta a da Baba (atravessa
  paredes). A Baba morre se ficar na mesma posicao que a Ghost, e a Ghost
  tambem a mata se interagir com a Flag (empurrar ou entrar na posicao dela).
  A Ghost desaparece se cair num buraco aberto.
- Acid: se a Baba o empurrar diretamente, morre. A Rock e o Acid atravessam-se, e
  quando ficam na mesma posicao a Rock desaparece.

Highscores
----------
- Sao guardados os 10 melhores jogos de sempre, ordenados por menor tempo e, em
  caso de empate, por menor numero de movimentos. Guardam-se tambem o numero de
  reinicios e o resultado de cada nivel.
- Formato (ficheiro de texto, campos separados por ';'):
  - 0;idJogo;tempoEmMs;movimentos;reinicios        (uma linha por jogo)
  - 1;idJogo;nivel;tempoEmMs;movimentos;reinicios  (uma linha por nivel desse jogo)
- Linhas mal formadas sao ignoradas e, se o ficheiro nao existir, a tabela
  aparece vazia.

Opcoes de desenho
-----------------
- GameElement (abstrata): base de todos os objetos do jogo. Guarda o que todos
  partilham, como a posicao e os metodos para a ler e alterar, para esse codigo
  nao se repetir em cada classe.
- GameCharacter (abstrata): agrupa as personagens que se movem, a Baba e a
  Ghost. O que e comum ao movimento das duas, como tentar andar numa direcao e
  ver o que existe na casa de destino, fica num so sitio.
- Words: Word (abstrata) agrupa o que todas as palavras tem em comum, e
  PropertyWord (abstrata) as palavras que dao uma propriedade a Box (WordWin,
  WordMove, WordStop), cada uma ligada a um valor do enumerado Property. Assim,
  acrescentar uma propriedade nova passa por criar uma subclasse e um valor no
  enumerado.
- Comportamento por polimorfismo: cada objeto decide o que lhe acontece, em
  vez de o motor testar o tipo (instanceof). Metodos de GameElement com
  comportamento por omissao, redefinidos pelas subclasses: isPushableBy,
  isPassable / isPassableBy, isWin, isLethal, hasKilledPlayer, onExplosion.
  O parametro "pusher" permite, por exemplo, que a Flag nao seja empurrada
  pela Baba ou que a Bomb so acenda com a Baba.
- Tickable: interface para os objetos cujo comportamento depende dos ticks do
  GameEngine (a Bomb implementa-a e o motor chama onTick a cada tick). Houve
  primeiro uma implementacao so para a Bomb. Criou-se a interface para facilitar
  novos objetos que dependam do tempo, sem precisarem de movimento: basta
  implementar Tickable.
- PlayerMoveListener: interface para os objetos que reagem ao movimento da
  Baba. Foi criada no inicio para a Ghost, mas serve para qualquer acao ligada a
  esse movimento, e facilita acrescentar novos objetos desse tipo.
- Regras com enumerado: Property (WIN, MOVE, STOP) e um EnumSet na Room
  guardam as regras ativas, recalculadas depois de cada movimento.
- Padroes: GameEngine e um Singleton e observador da GUI (Observer);
  ElementFactory concentra a criacao de objetos a partir dos ficheiros de nivel.
- Excecoes: InvalidLevelException assinala ficheiros de nivel invalidos (ficheiro
  vazio, mapa incompleto, caracter ou objeto desconhecido, posicao fora do mapa,
  falta da Baba, etc.) com o ficheiro e a linha, e o motor mostra a mensagem.
- Ficheiros: leitura dos niveis e leitura/escrita dos highscores.
- Score implementa Comparable<Score> para ordenar os jogos.
- Tempo: um tick dura 500 ms, por isso o rastilho da Bomb (10 ticks) dura 5 segundos.

Pressupostos e interpretacoes
-----------------------------
- Uma Rock pode empurrar uma palavra; so uma palavra atras de outra palavra
  bloqueia o empurrao.
- Uma Box no buraco deixa de poder ser empurrada, mesmo com BOX IS MOVE.
- A Flag nao pode ser empurrada diretamente pela Baba.
- Uma explosao nunca destroi o buraco nem o chao.

Declaracao de uso de IA
-----------------------
Ver o ficheiro UsoIA.
