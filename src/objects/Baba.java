package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Baba extends GameElement {

    private String direction;

    /**
     * Cria a Baba numa posicao, virada para uma direcao.
     * @param position posicao inicial
     * @param direction letra da direcao inicial (u, r, d ou l)
     */
    public Baba(Point2D position, String direction) {
        super(position, LAYER_CHARACTER);
        this.direction = direction;
    }

    /**
     * Devolve o nome da imagem, que depende da direcao (baba-u, baba-r, ...).
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "baba-" + direction;
    }

    /**
     *
     * Altera a posicao do baba
     * @param d Direcao onde vai o baba
     * @return true se a baba moveu-se
     */
    public boolean move(Direction d) {
        this.direction = Direction.getName(d);

        Point2D newPos = getPosition().plus(d.asVector());
        if (!getRoom().isInside(newPos))
            return false;

        for (GameElement e : getRoom().getTiles(newPos)) {
            if (e.isWin()) {
                GameEngine.getInstance().loadNextLevel();
                return true;
            }
            if (e.canBePushedTo(d, this))
                e.push(d, this);
            else if (!e.isPassable())
                return false;
        }

        setPosition(newPos);
        return true;
    }
}
