package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends GameElement {

    /**
     * Cria um Hole na posicao indicada.
     * @param position posicao na grid
     */
    public Hole(Point2D position) {
        super(position, LAYER_DECOR);
    }

    @Override
    public boolean isLethal(){
        return isOpen();
    }

    private boolean isOpen() {
        return !getRoom()
                .getTiles(getPosition()).stream()
                .anyMatch(e -> e instanceof Box);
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
        return "hole";
    }
}
