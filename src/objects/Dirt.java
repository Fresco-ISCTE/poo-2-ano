package objects;

import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;

public class Dirt extends GameElement {

    /**
     * Cria a Dirt na posicao indicada.
     * @param position posicao na grid
     */
    public Dirt(Point2D position) {
        super(position, LAYER_FLOOR);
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
     * A terra nao e afetada por explosoes.
     */
    @Override
    public void onExplosion() {
        // A terra nao explode
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "dirt";
    }
}
