package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class GameCharacter extends GameElement{

    private String direction;

    /**
     * Cria um elemento numa posicao e camada.
     *
     * @param position posicao inicial na grid
     * @param layer    camada de desenho
     */
    protected GameCharacter(Point2D position, int layer, String direction) {
        super(position, layer);
        this.direction = direction;
    }

    /**
     * Altera a posicao da ghost, empurrando o que estiver a frente.
     * @param d direcao do movimento
     * @return true se a ghost se moveu
     */
    public boolean move(Direction d) {
        this.direction = letterFor(d);

        Point2D newPos = getPosition().plus(d.asVector());
        if (!getRoom().isInside(newPos))
            return false;

        for (GameElement e : getRoom().getTiles(newPos)) {
            if (e.canBePushedTo(d, this))
                e.push(d, this);
            else if (!e.isPassable())
                return false;
        }

        setPosition(newPos);
        return true;
    }

    /**
     * Converte uma direcao na letra usada no nome da imagem (u, r, d, l).
     * @param d direcao
     * @return letra correspondente
     */
    private static String letterFor(Direction d) {
        switch (d) {
            case UP: return "u";
            case DOWN: return "d";
            case LEFT: return "l";
            default: return "r";
        }
    }

    public String getDirection() {
        return direction;
    }
}
