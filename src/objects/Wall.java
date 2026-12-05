package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;

public class Wall extends GameElement {

    /**
     * Cria uma Wall na posicao indicada.
     * @param position posicao na grid
     */
    public Wall(Point2D position) {
        super(position, LAYER_WALL);
    }

    /**
     * Uma explosao transforma a Wall numa CrackedWall, na mesma posicao.
     */
    @Override
    public void onExplosion() {
        getRoom().removeElement(this);

        CrackedWall cw = new CrackedWall(super.getPosition());
        getRoom().addElement(cw);

        ImageGUI.getInstance().addImage(cw);
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "wall";
    }
}
