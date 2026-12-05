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
     * Altera a posicao da baba, empurrando o que estiver a frente.
     * @param d direcao do movimento
     * @return true se a baba se moveu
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
     * Quando atingida por uma explosao a Baba morre, por isso o nivel e reiniciado.
     */
    @Override
    public void onExplosion() {
        GameEngine.getInstance().restartLevel();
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
}