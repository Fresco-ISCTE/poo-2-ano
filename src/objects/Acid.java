package objects;

import pt.iscte.poo.utils.Point2D;

public class Acid extends GameElement {

    /**
     * Cria uma Box na posicao indicada.
     * @param position posicao na grid
     */
    public Acid(Point2D position) {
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
        return "acid";
    }

}