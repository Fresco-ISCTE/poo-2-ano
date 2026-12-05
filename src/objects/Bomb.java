package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameElement {

    private int bombTimer = -1;

    /**
     * Cria uma Bomb na posicao indicada.
     * @param position posicao na grid
     */
    public Bomb(Point2D position) {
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

    @Override
    public boolean push(Direction d, GameElement pusher){
        if (super.push(d, pusher)) {
            if (pusher instanceof Baba)
                bombTimer = 10;
            return true;
        }
        return false;
    }

    public void tickBombTimer() {
        bombTimer--;
    }

    public int getBombTimer() {
        return bombTimer;
    }

    public void explode() {
        for (Point2D p : super.getPosition().getWideNeighbourhoodPoints()) {
            for (GameElement e : getRoom().getTiles(p)) {
                e.onExplosion();
                if (e instanceof Baba)
                    return ;
            }
        }

        getRoom().removeElement(this);
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "bomb";
    }
}
