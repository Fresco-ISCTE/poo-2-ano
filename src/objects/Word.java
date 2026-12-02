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

    /**
     * Uma Word pode ser empurrada por qualquer elemento, exceto por outra Word.
     * @param pusher elemento que empurra
     * @return true se pusher nao for uma Word
     */
    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return !(pusher instanceof Word);
    }

}
