package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Hole extends GameElement implements PlayerMoveListener {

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

    @Override
    public void onPlayerMove(Direction d) {
        if (!isOpen())
            return ;

        for (GameElement e : getRoom().getTiles(getPosition()))
            if (e.getLayer() >= GameElement.LAYER_OBJECT)
                getRoom().removeElement(e);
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
