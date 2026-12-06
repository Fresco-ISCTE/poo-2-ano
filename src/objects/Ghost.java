package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends GameCharacter implements PlayerMoveListener {

    private boolean touchedFlag = false;

    /**
     * Cria a ghost numa posicao, virada para uma direcao.
     * @param position posicao inicial
     * @param direction letra da direcao inicial (u, r, d ou l)
     */
    public Ghost(Point2D position, String direction) {
        super(position, LAYER_CHARACTER, direction);
    }

    /**
     * Devolve o nome da imagem, que depende da direcao (ghost-u, ghost-r, ...).
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "ghost-" + super.getDirection();
    }

    /**
     * A ghost e atravessavel: os objetos empurrados pelo jogador passam atraves dela
     * e a Baba consegue entrar na sua posicao (e morre).
     * @return sempre true
     */
    @Override
    public boolean isPassable() {
        return true;
    }

    /**
     * A Baba morre se ficar na mesma posicao que a ghost.
     * @return sempre true
     */
    @Override
    public boolean isLethal() {
        return true;
    }

    /**
     * A ghost atravessa paredes e entra na posicao da Baba.
     * Continua bloqueada pelo resto (p.e. Box com BOX IS STOP).
     * @param e elemento na posicao de destino
     * @return true se o elemento bloquear a ghost
     */
    @Override
    protected boolean isBlockedBy(GameElement e) {
        if (e instanceof Wall || e instanceof Baba)
            return false;
        return super.isBlockedBy(e);
    }

    /**
     * Move a ghost, registando se tentou interagir com a Flag
     * (empurrando-a ou entrando na sua posicao).
     * @param d direcao do movimento
     * @return true se a ghost se moveu
     */
    @Override
    public boolean move(Direction d) {
        Point2D next = getPosition().plus(d.asVector());
        touchedFlag = getRoom().isInside(next)
                && getRoom().getTiles(next).stream().anyMatch(e -> e instanceof Flag);
        return super.move(d);
    }

    /**
     * A ghost mata o jogador se, no ultimo movimento, interagiu com a Flag.
     * @return true se tocou na Flag
     */
    @Override
    public boolean hasKilledPlayer() {
        return touchedFlag;
    }

    /**
     * Quando o jogador se move, a ghost move-se na direcao oposta.
     * @param d direcao em que o jogador se moveu
     */
    @Override
    public void onPlayerMove(Direction d) {
        move(d.opposite());
    }
}