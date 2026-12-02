package objects;

import pt.iscte.poo.utils.Point2D;

public class Rock extends GameElement {

    /**
     * Cria uma Rock na posicao indicada.
     * @param position posicao na grid
     */
    public Rock(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    /**
     * Pode ser empurrada por qualquer elemento.
     * @param pusher elemento que empurra
     * @return sempre true
     */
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
        return "rock";
    }
}
