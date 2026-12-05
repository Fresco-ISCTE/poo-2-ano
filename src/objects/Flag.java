package objects;

import pt.iscte.poo.utils.Point2D;

public class Flag extends GameElement {

    /**
     * Cria uma Flag na posicao indicada.
     * @param position posicao na grid
     */
    public Flag(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    /**
     * A Flag pode ser empurrada por outros elementos, mas nao pela Baba.
     * @param pusher elemento que empurra
     * @return true se pusher nao for a Baba
     */
    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return !(pusher instanceof Baba);
    }

    /**
     * A Baba pode ficar em cima da Flag (e assim que ganha o nivel).
     * @return sempre true
     */
    @Override
    public boolean isPassable() {
        return true;
    }
    
    /**
     * Tocar na Flag faz ganhar o nivel.
     * @return sempre true
     */
    @Override
    public boolean isWin() {
        return true;
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "flag";
    }
}
