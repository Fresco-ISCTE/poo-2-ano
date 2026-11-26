package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameElement {

    /**
     * Cria uma Bomb na posicao indicada.
     * @param position posicao na grid
     */
    public Bomb(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return true;
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "bomb";
    }
}
