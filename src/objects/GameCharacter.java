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
     * Altera a posicao do GameCharacter, empurrando o que estiver a frente.
     * @param d direcao do movimento
     * @return true o GameCharacter se moveu
     */
    public boolean move(Direction d) {
        this.direction = letterFor(d);

        Point2D newPos = getPosition().plus(d.asVector());
        if (!getRoom().isInside(newPos))
            return false;

        for (GameElement e : getRoom().getTiles(newPos)) {
            if (e.canBePushedTo(d, this))
                e.push(d, this);
            else if (isBlockedBy(e))
                return false;
        }

        setPosition(newPos);
        return true;
    }

    /**
     * Indica se um elemento que nao pode ser empurrado impede a personagem de avancar.
     * Por omissao bloqueia tudo o que nao for atravessavel; as subclasses podem alterar.
     * @param e elemento na posicao de destino
     * @return true se o elemento bloquear a personagem
     */
    protected boolean isBlockedBy(GameElement e) {
        return !e.isPassableBy(this);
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

    /**
     * Devolve a letra da direcao para onde a personagem esta virada.
     * @return letra da direcao (u, r, d ou l)
     */
    public String getDirection() {
        return direction;
    }
}