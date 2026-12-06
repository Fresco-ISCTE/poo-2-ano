package objects;

import pt.iscte.poo.utils.Point2D;

public class Box extends GameElement {

    /**
     * Cria uma Box na posicao indicada.
     * @param position posicao na grid
     */
    public Box(Point2D position) {
        super(position, LAYER_OBJECT);
    }

    /**
     * Indica se a Box tem uma propriedade, segundo as regras ativas no nivel.
     * @param p propriedade a verificar
     * @return true se a regra BOX IS p estiver formada
     */
    private boolean has(Property p) {
        return getRoom().boxHas(p);
    }

    /**
     * Sem regras a Box e transponivel. Com STOP fica intransponivel; com MOVE
     * tambem, porque e empurrada, exceto se estiver a tapar um buraco.
     * @return true se outros elementos puderem ficar em cima da Box
     */
    @Override
    public boolean isPassable() {
        if (has(Property.STOP))
            return false;
        return !has(Property.MOVE) || isOnHole();
    }

    /**
     * A Box so pode ser empurrada com BOX IS MOVE e se nao estiver a tapar um buraco.
     * @param pusher elemento que empurra
     * @return true se puder ser empurrada
     */
    @Override
    protected boolean isPushableBy(GameElement pusher) {
        return has(Property.MOVE) && !isOnHole();
    }

    /**
     * Com BOX IS WIN, tocar na Box faz ganhar o nivel.
     * @return true se a regra BOX IS WIN estiver formada
     */
    @Override
    public boolean isWin() {
        return has(Property.WIN);
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "box";
    }


    /**
     * Indica se a Box esta a tapar um buraco.
     * @return true se houver um Hole na mesma posicao
     */
    private boolean isOnHole() {
        return getRoom()
                .getTiles(getPosition())
                .stream()
                .anyMatch(e -> e instanceof Hole);
    }

}
