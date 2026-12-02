package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Box extends GameElement {
    private boolean Pushable = false;

    /**
     * Cria uma Box na posicao indicada.
     * @param position posicao na grid
     */
    public Box(Point2D position) {
        super(position, LAYER_OBJECT);
        Passable = true;
    }

    //Luis, depois temos de alterar isto por causa da regra das Words, nao sei ainda como fazer
    /**
     * Indica se outros elementos podem passar por cima da Box.
     * @return true se for atravessavel
     */
    @Override
    public boolean isPassable(){
        return Passable;
    }

    /**
     * Indica se a Box pode ser empurrada (por agora nunca pode).
     * @param pusher elemento que empurra
     * @return valor do atributo Pushable
     */
    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return Pushable;
    }

    /**
     * Indica se a Box faz ganhar o nivel, o que depende da regra BOX IS WIN estar formada.
     * @return true se a regra BOX IS WIN estiver ativa
     */
    @Override
    public boolean isWin() {
        return GameEngine.getInstance().getBoxIsWin();
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "box";
    }
}
