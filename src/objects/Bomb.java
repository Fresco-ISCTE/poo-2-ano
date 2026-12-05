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

    /**
     * Empurra a bomba e, se quem empurrou foi a Baba, acende o rastilho (10 ticks).
     * @param d direcao do empurrao
     * @param pusher elemento que empurra
     * @return true se a bomba foi empurrada
     */
    @Override
    public boolean push(Direction d, GameElement pusher){
        if (super.push(d, pusher)) {
            if (pusher instanceof Baba)
                bombTimer = 10;
            return true;
        }
        return false;
    }

    /**
     * Faz passar um tick no rastilho (diminui o contador de 1).
     */
    public void tickBombTimer() {
        bombTimer--;
    }

    /**
     * Devolve o contador do rastilho.
     * @return ticks que faltam para explodir, ou -1 se o rastilho nao esta aceso
     */
    public int getBombTimer() {
        return bombTimer;
    }

    /**
     * Explode: aplica onExplosion a tudo o que esta nas 8 posicoes adjacentes e remove a bomba.
     * Se a Baba for atingida o nivel reinicia e a explosao termina logo.
     */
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
