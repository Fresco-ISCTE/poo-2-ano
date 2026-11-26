package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Box extends GameElement {

    /**
     * Cria uma Box na posicao indicada.
     * @param position posicao na grid
     */
    public Box(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    //Luis, depois temos de alterar isto por causa da regra das Words, nao sei ainda como fazer
    @Override
    public boolean isPassable(){
        return true;
    }

    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return false;
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "box";
    }
}
