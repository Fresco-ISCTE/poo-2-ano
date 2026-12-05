package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class GameElement implements ImageTile {

    public static final int LAYER_FLOOR = 5;

    public static final int LAYER_DECOR = 10;

    public static final int LAYER_WALL = 15;

    public static final int LAYER_OBJECT = 20;

    public static final int LAYER_WORD = 22;

    public static final int LAYER_CHARACTER = 25;

    private Point2D position;
    private final int layer;

    /**
     * Indica se o elemento pode ser empurrado uma posicao na direcao indicada.
     * Verifica em cadeia os elementos da posicao seguinte (tem de ser atravessaveis ou empurraveis).
     * @param d direcao do empurrao
     * @param pusher elemento que empurra
     * @return true se puder ser empurrado
     */
    protected boolean canBePushedTo(Direction d, GameElement pusher){
        if (!isPushableBy(pusher))
            return false;

        Point2D next = getPosition().plus(d.asVector());
        if (!getRoom().isInside(next))
            return false;

        for (GameElement e : getRoom().getTiles(next)) {
            if (!e.canBePushedTo(d, this) && !e.isPassable())
                return false;
        }
        return true;
    }

    /**
     * Indica se o elemento pode ser empurrado por outro. Por omissao nao pode.
     * @param pusher elemento que empurra
     * @return true se puder ser empurrado por pusher
     */
    protected boolean isPushableBy(GameElement pusher) {
        return false;
    }

    /**
     * Indica se outros elementos podem ocupar a mesma posicao que este.
     * Por omissao nao podem; os elementos atravessaveis sobrepoem.
     * @return true se for atravessavel
     */
    public boolean isPassable(){
        return false;
    }

    /**
     * Indica se tocar neste elemento faz ganhar o nivel. Por omissao nao faz.
     * @return true se for um elemento de vitoria
     */
    public boolean isWin() {
        return false;
    }

    /**
     * Empurra o elemento uma posicao na direcao indicada, empurrando tambem os que estiverem a frente.
     * @param d direcao do empurrao
     * @param pusher elemento que empurra
     * @return true se o elemento foi empurrado
     */
    public boolean push(Direction d, GameElement pusher){
        if (!canBePushedTo(d, pusher))
            return false;

        Point2D next = getPosition().plus(d.asVector());
        for (GameElement e : getRoom().getTiles(next)) {
            if (e.canBePushedTo(d, this))
                e.push(d, this);
        }

        setPosition(next);
        return true;
    }

    /**
     * Devolve o nivel onde o elemento se encontra (o nivel atual).
     * @return o nivel atual
     */
    public Room getRoom() {
        return GameEngine.getInstance().getCurrentRoom();
    }

    /**
     * Cria um elemento numa posicao e camada.
     * @param position posicao inicial na grid
     * @param layer camada de desenho
     */
    protected GameElement(Point2D position, int layer) {
        this.position = position;
        this.layer = layer;
    }

    /**
     * Devolve a posicao atual do elemento na grid.
     * @return posicao atual
     */
    @Override
    public Point2D getPosition() {
        return position;
    }

    /**
     * Altera a posicao do elemento.
     * @param position nova posicao
     */
    protected void setPosition(Point2D position) {
        this.position = position;
    }

    /**
     * Devolve a camada de desenho do elemento.
     * @return camada de desenho
     */
    @Override
    public int getLayer() {
        return layer;
    }

    /**
     * Devolve o nome da imagem do elemento (sem extensao).
     * @return nome da imagem
     */
    @Override
    public abstract String getName();

    /**
     * Indica se o elemento esta num buraco.
     * @return true se houver um Hole na mesma posicao
     */
    public boolean isOnHole() {
        return getRoom().getTiles(getPosition()).stream().anyMatch(e -> e instanceof Hole);
    }

    public boolean isOnOpenHole() {
        return isOnHole() && !getRoom().getTiles(getPosition()).stream().anyMatch(e -> e instanceof Box);
    }

    public void onHole() {
        if (isOnOpenHole())
            getRoom().removeElement(this);
    }
}
