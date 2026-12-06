package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends GameElement {

    /**
     * Cria um Hole na posicao indicada.
     * @param position posicao na grid
     */
    public Hole(Point2D position) {
        super(position, LAYER_DECOR);
    }

    /**
     * Um buraco aberto (sem Box) mata a Baba.
     * @return true se o buraco estiver aberto
     */
    @Override
    public boolean isLethal(){
        return isOpen();
    }

    /**
     * Indica se o buraco esta aberto, isto e, sem nenhuma Box a tapa-lo.
     * @return true se nao houver Box na mesma posicao
     */
    private boolean isOpen() {
        return !getRoom()
                .getTiles(getPosition()).stream()
                .anyMatch(e -> e instanceof Box);
    }

    /**
     * Se o buraco estiver aberto, os objetos que estejam nele desaparecem
     * (incluindo o ghost). Chamado depois de todos os elementos se moverem.
     */
    public void swallow() {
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

    /**
     * O buraco faz parte do mapa e nao desaparece com a explosao.
     */
    @Override
    public void onExplosion() {
    }
}