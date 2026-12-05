package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import objects.Baba;
import objects.Bomb;
import objects.GameElement;
import objects.PlayerMoveListener;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.score.LevelScore;
import pt.iscte.poo.score.Score;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {

    private static final GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";
    private static final int TILE_SIZE = 50;

    private Room currentRoom;
    private int currentLevel;
    private int lastTickProcessed = 0;
    private int moves = 0;

    private int levelRestarts = 0;
    private Instant levelStartTime;
    private int totalMoves = 0;

    private final Instant gameStartTime = Instant.now();
    private boolean gameOver = false;

    private final ArrayList<LevelScore> levelScores = new ArrayList<LevelScore>();
    private final String currentGameUUID = String.valueOf(UUID.randomUUID());

    /**
     * Construtor privado (singleton): carrega o primeiro nivel.
     */
    private GameEngine() {
        loadLevel(0);
    }

    /**
     * Devolve a instancia unica do motor de jogo.
     * @return o motor de jogo
     */
    public static GameEngine getInstance() {
        return INSTANCE;
    }

    /**
     * Devolve o ficheiro do nivel n.
     * @param n numero do nivel
     * @return ficheiro rooms/roomN.txt
     */
    private static File levelFile(int n) {
        return new File(ROOMS_DIRECTORY, "room" + n + ".txt");
    }

    /**
     * Carrega o nivel n a partir do ficheiro rooms/roomN.txt e mostra-o na GUI.
     * Em caso de erro mostra uma mensagem com a causa.
     * @param n numero do nivel
     */
    public void loadLevel(int n) {
        File f = levelFile(n);
        try {
            currentRoom = Room.readRoom(f);
            currentLevel = n;
            moves = 0;
            levelStartTime = Instant.now();
            currentRoom.updateRules();
            showRoom();
        } catch (FileNotFoundException e) {
            ImageGUI.getInstance().showMessage("Erro", "Ficheiro de nivel nao encontrado: " + f.getPath());
        } catch (InvalidLevelException e) {
            ImageGUI.getInstance().showMessage("Nivel invalido", e.getMessage());
        }
    }

    /**
     * Ajusta o tamanho da janela ao nivel atual e envia todas as imagens para a GUI.
     * So e chamado ao carregar ou reiniciar um nivel.
     */
    private void showRoom() {
        ImageGUI gui = ImageGUI.getInstance();
        gui.setSize(currentRoom.getCols() * TILE_SIZE, currentRoom.getRows() * TILE_SIZE);
        gui.clearImages();
        gui.addImages(currentRoom.getAllElements());
        updateStatus();
        gui.update();
    }

    /**
     * Atualiza a barra de estado com o nivel atual e os movimentos.
     */
    private void updateStatus() {
        ImageGUI.getInstance().setStatusMessage(
                "GameUUID: " + currentGameUUID + " - Nivel:" + currentLevel +
                        " - Movimentos: " + moves +
                        " - Total: " + totalMoves +
                        " - Level Restarts: " + levelRestarts);
    }

    /**
     * Chamado pela GUI quando ha uma tecla pressionada ou um tick.
     * @param source objeto observado que gerou a notificacao
     */
    @Override
    public void update(Observed source) {
        if (currentRoom == null || gameOver)
            return;

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();

            if (k == KeyEvent.VK_R) {
                restartLevel();
            } else if (Direction.isDirection(k)) {
                Direction d = Direction.directionFor(k);

                if (getPlayer().move(d)) {
                    moves++;
                    totalMoves++;
                    afterMove(d);
                }
                updateStatus();
            }
        }

        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
            processTick();
        }
        ImageGUI.getInstance().update();
    }

    /**
     * Depois de um movimento do jogador: verifica se morreu, move os elementos que
     * reagem ao jogador, resolve os buracos, recalcula as regras e verifica a vitoria.
     * @param d direcao em que o jogador se moveu
     */
    private void afterMove(Direction d) {
        if (playerDied())
            return;

        for (PlayerMoveListener listener : currentRoom.getPlayerMoveListeners())
            listener.onPlayerMove(d);

        if (playerDied())
            return;

        currentRoom.updateRules();
        if (currentRoom.hasConflictingRules()) {
            ImageGUI.getInstance().update();
            ImageGUI.getInstance().showMessage("Regras contraditorias", "O nivel vai recomecar.");
            restartLevel();
        } else if (currentRoom.isPlayerOnWin()) {
            levelWon();
        }
    }

    /**
     * Passa ao nivel seguinte ou, se nao houver mais niveis, termina o jogo.
     */
    private void levelWon() {
        ImageGUI gui = ImageGUI.getInstance();
        gui.update();
        saveLevelScore();
        int next = currentLevel + 1;
        if (levelFile(next).exists()) {
            gui.showMessage("Nivel completo", "A carregar o nivel " + next);
            levelRestarts = 0;
            loadLevel(next);
        } else {
            gameOver = true;
            saveScore();
            gui.showMessage("Fim do jogo", "Parabens! Total de movimentos: " + totalMoves);
            gui.showMessage("Scores", Score.read());
        }
    }

    /**
     * Se o jogador estiver numa posicao mortal, reinicia o nivel.
     * @return true se o jogador morreu
     */
    private boolean playerDied() {
        if (!currentRoom.isPlayerOnLethal())
            return false;

        restartLevel();

        return true;
    }

    /**
     * Reinicia o nivel atual depois de o jogador perder, contando mais um reinicio.
     */
    public void restartLevel() {
        ImageGUI.getInstance().showMessage("You lost!", "restarting level");
        levelRestarts++;
        loadLevel(currentLevel);
    }

    /**
     * Guarda no ficheiro de pontuacoes o resultado do jogo completo.
     */
    private void saveScore(){
        try {
            Score.write(
                    new Score(
                            currentGameUUID,
                            levelScores,
                            totalMoves,
                            Duration.between(gameStartTime, Instant.now() )
                    )
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Regista o resultado do nivel que acabou de ser concluido (tempo, movimentos e reinicios).
     */
    private void saveLevelScore(){
        this.levelScores.add(
                new LevelScore(
                        currentGameUUID,
                        currentLevel,
                        Duration.between(levelStartTime, Instant.now() ),
                        moves,
                        levelRestarts
                )
        );
    }
    /**
     * Processa a passagem de um tick (usado mais tarde, p.e. pelo rastilho da bomba).
     */
    private void processTick() {
        List<GameElement> copy = new ArrayList<>(currentRoom.getAllElements());

        for (GameElement e : copy ) {
            if (e instanceof Bomb) {
                if (((Bomb) e).getBombTimer() > 0) {
                    ((Bomb) e).tickBombTimer();
                }
                if (((Bomb) e).getBombTimer() == 0) {
                    ((Bomb) e).explode();
                }
            }
        }

        lastTickProcessed++;
    }

    /**
     * Devolve o nivel atual.
     * @return o nivel atual
     */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * Devolve a personagem controlada pelo jogador.
     * @return a Baba do nivel atual
     */
    public Baba getPlayer() {
        return getCurrentRoom().getPlayer();
    }
}