package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends GameElement implements PlayerMoveListener {

    private String direction;

    /**
     * Cria a ghost numa posicao, virada para uma direcao.
     * @param position posicao inicial
     * @param direction letra da direcao inicial (u, r, d ou l)
     */
    public Ghost(Point2D position, String direction) {
        super(position, LAYER_CHARACTER);
        this.direction = direction;
    }

    /**
     * Devolve o nome da imagem, que depende da direcao (ghost-u, ghost-r, ...).
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "ghost-" + direction;
    }

    /**
     * Altera a posicao da ghost, empurrando o que estiver a frente.
     * @param d direcao do movimento
     * @return true se a ghost se moveu
     */
    private boolean move(Direction d) {
        this.direction = letterFor(d);

        Point2D newPos = getPosition().plus(d.asVector());
        if (!getRoom().isInside(newPos))
            return false;

        setPosition(newPos);
        return true;
    }

    /**
     * Outros elementos podem ocupar a mesma posicao que o Ghost.
     * @return sempre true
     */
    @Override
    public boolean isPassable() {
        return true;
    }

    /**
     * Converte uma direcao na letra usada no nome da imagem (u, r, d, l).
     * @param d direcao
     * @return letra correspondente
     */
    private static String letterFor(Direction d) {
        switch (d) {
            case UP: return "u";
            case DOWN: return "d";
            case LEFT: return "l";
            default: return "r";
        }
    }

    /**
     * Quando a Baba se move, o Ghost move-se na direcao contraria.
     * @param d direcao em que a Baba se moveu
     */
    @Override
    public void onPlayerMove(Direction d) {
        move(d.opposite());
    }

}