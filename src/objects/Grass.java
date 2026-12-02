package objects;

import pt.iscte.poo.utils.Point2D;

public class Grass extends GameElement {

    /**
     * Cria uma Grass na posicao indicada.
     * @param position posicao na grid
     */
    public Grass(Point2D position) {
        super(position, LAYER_DECOR);
    }

    /**
     * Indica que outros elementos podem passar por cima.
     * @return sempre true
     */
    @Override
    public boolean isPassable(){
        return true;
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "grass";
    }
}
