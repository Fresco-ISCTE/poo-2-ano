package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

import objects.*;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class GameEngine implements Observer {

    private static final GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";
    private static final int TILE_SIZE = 50;

    private Room currentRoom;
    private int currentLevel;
    private int lastTickProcessed = 0;
    private int moves = 0;

    /**
     * Indica se a regra BOX IS WIN esta formada no nivel atual.
     */
    private boolean boxIsWin = false;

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
     * Carrega o nivel n a partir do ficheiro rooms/roomN.txt e mostra-o na GUI.
     * Em caso de erro mostra uma mensagem com a causa.
     * @param n numero do nivel
     */
    public void loadLevel(int n) {
        File f = new File(ROOMS_DIRECTORY, "room" + n + ".txt");
        try {
            Room room = Room.readRoom(f);
            currentRoom = room;
            currentLevel = n;
            checkWordRules();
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
     * Atualiza a barra de estado com o nivel atual, o numero de movimentos e o estado da regra BOX IS WIN.
     */
    private void updateStatus() {
        ImageGUI.getInstance().setStatusMessage(
                "Nivel " + currentLevel +
                " - Moves: " + moves +
                " - BoxIsWin: " + boxIsWin);
    }

    /**
     * Chamado pela GUI quando ha uma tecla pressionada ou um tick.
     * @param source objeto observado que gerou a notificacao
     */
    @Override
    public void update(Observed source) {
        if (currentRoom == null)
            return;

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();

            if (Direction.isDirection(k)) {
                Direction d = Direction.directionFor(k);

                if (getPlayer().move(d)) {
                    moves++;
                }
                checkWordRules();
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
     * Indica se, a seguir a uma posicao e na direcao dada, estao as palavras IS e WIN.
     * @param p posicao da primeira palavra da frase (ex.: BOX)
     * @param d direcao de leitura (RIGHT ou DOWN)
     * @return true se as duas posicoes seguintes tiverem IS e WIN
     */
    private boolean isSentence(Point2D p, Direction d) {
        Point2D nextPos = p.plus(d.asVector());
        if (currentRoom.isWord(nextPos, WordIs.class))
            if (currentRoom.isWord(nextPos.plus(d.asVector()), WordWin.class))
                return true;
        return false;
    }

    /**
     * Percorre as palavras do nivel e atualiza as regras ativas.
     * Por agora so verifica a regra BOX IS WIN, na horizontal e na vertical.
     */
    private void checkWordRules() {
        boxIsWin = false;
        List<GameElement> elements =  getCurrentRoom().getAllElements();
        for (GameElement e : elements)
            if (e instanceof WordBox) {
                if (isSentence(e.getPosition(), Direction.RIGHT) || isSentence(e.getPosition(), Direction.DOWN))
                    boxIsWin = true;
            }
    }

    /**
     * Indica se a regra BOX IS WIN esta ativa.
     * @return true se a Box for um elemento de vitoria
     */
    public boolean getBoxIsWin() {
        return boxIsWin;
    }

    /**
     * Processa a passagem de um tick (usado mais tarde, p.e. pelo rastilho da bomba).
     */
    private void processTick() {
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

    /**
     * Mostra uma mensagem e carrega o nivel seguinte.
     */
    public void loadNextLevel() {
        ImageGUI.getInstance().showMessage("Next level", "Loading level: " + (currentLevel + 1));
        loadLevel(currentLevel + 1);
    }
}
