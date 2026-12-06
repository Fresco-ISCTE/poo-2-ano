package objects;

import pt.iscte.poo.utils.Point2D;

public class Rock extends GameElement {

    /**
     * Cria uma Rock na posicao indicada.
     * @param position posicao na grid
     */
    public Rock(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    /**
     * A pedra pode ser empurrada por qualquer elemento exceto o acido,
     * que em vez de a empurrar entra na sua posicao e derrete-a.
     * @param pusher elemento que empurra
     * @return true se pusher nao for um Acid
     */
    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return !(pusher instanceof Acid);
    }

    /**
     * So o acido pode ficar em cima da pedra (para a derreter).
     * @param who elemento que quer entrar
     * @return true se who for um Acid
     */
    @Override
    public boolean isPassableBy(GameElement who) {
        return who instanceof Acid;
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "rock";
    }
}