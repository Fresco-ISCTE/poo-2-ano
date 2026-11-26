package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class Word extends GameElement {

    /**
     * Cria um elemento numa posicao e camada.
     *
     * @param position posicao inicial na grid
     * @param layer    camada de desenho
     */
    protected Word(Point2D position, int layer) {
        super(position, layer);
    }

    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return !(pusher instanceof Word);
    }

}
