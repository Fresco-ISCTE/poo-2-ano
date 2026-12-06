package objects;

import java.util.List;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameElement implements Tickable {

    private static final int FUSE_TICKS = 10;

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
            if (pusher instanceof Baba && bombTimer < 0)
                bombTimer = FUSE_TICKS;
            return true;
        }
        return false;
    }

    /**
     * A cada tick, se o rastilho estiver aceso, desconta um tick e explode quando chega a zero.
     */
    @Override
    public void onTick() {
        if (bombTimer <= 0)
            return;
        bombTimer--;
        if (bombTimer == 0)
            explode();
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
     * Se a Baba estiver na area, o nivel fica marcado como perdido (o motor reinicia o nivel).
     */
    public void explode() {
        List<Point2D> area = getPosition().getWideNeighbourhoodPoints();
        if (area.contains(getRoom().getPlayer().getPosition()))
            getRoom().killPlayer();
        for (Point2D p : area)
            for (GameElement e : getRoom().getTiles(p))
                e.onExplosion();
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