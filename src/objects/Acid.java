package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Acid extends GameElement {

    private boolean pushedByPlayer = false;

    /**
     * Cria um Acid na posicao indicada.
     * @param position posicao na grid
     */
    public Acid(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    /**
     * O acido pode ser empurrado por qualquer elemento exceto a pedra,
     * que em vez de o empurrar entra na sua posicao e derrete.
     * @param pusher elemento que empurra
     * @return true se pusher nao for uma Rock
     */
    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return !(pusher instanceof Rock);
    }

    /**
     * So a pedra pode ficar em cima do acido (para depois derreter).
     * @param who elemento que quer entrar
     * @return true se who for uma Rock
     */
    @Override
    public boolean isPassableBy(GameElement who) {
        return who instanceof Rock;
    }

    /**
     * Empurra o acido. Se for movido diretamente pela Baba, a Baba morre.
     * @param d direcao do empurrao
     * @param pusher elemento que empurra
     * @return true se o acido se moveu
     */
    @Override
    public boolean push(Direction d, GameElement pusher) {
        if (!super.push(d, pusher))
            return false;
        if (pusher instanceof Baba)
            pushedByPlayer = true;
        return true;
    }

    /**
     * O acido mata o jogador se tiver sido empurrado diretamente por ele.
     * @return true se a Baba empurrou o acido
     */
    @Override
    public boolean hasKilledPlayer() {
        return pushedByPlayer;
    }

    /**
     * Derrete as pedras que estejam na mesma posicao que o acido.
     */
    public void meltRocks() {
        for (GameElement e : getRoom().getTiles(getPosition()))
            if (e instanceof Rock)
                getRoom().removeElement(e);
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "acid";
    }
}