package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class PushableElement extends GameElement {
    /**
     * Cria um elemento numa posicao e camada.
     *
     * @param position posicao inicial na grid
     * @param layer    camada de desenho
     */
    protected PushableElement(Point2D position, int layer) {
        super(position, layer);
    }

    public boolean push(Direction d) {
        Point2D newPos = getPosition().plus(d.asVector());

        if (!GameEngine.getInstance().getCurrentRoom().isWall(newPos) && GameEngine.getInstance().getCurrentRoom().isInside(newPos)) {
            setPosition(newPos);
            return true;
        }
        return false;
    }
}
