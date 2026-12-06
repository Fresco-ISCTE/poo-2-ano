package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends GameCharacter implements PlayerMoveListener {

    /**
     * Cria a ghost numa posicao, virada para uma direcao.
     * @param position posicao inicial
     * @param direction letra da direcao inicial (u, r, d ou l)
     */
    public Ghost(Point2D position, String direction) {
        super(position, LAYER_CHARACTER, direction);
    }

    /**
     * Devolve o nome da imagem, que depende da direcao (ghost-u, ghost-r, ...).
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "ghost-" + super.getDirection();
    }


    @Override
    public boolean isPassable() {
        return true;
    }

    @Override
    public void onPlayerMove(Direction d) {
        move(d.opposite());
    }

}