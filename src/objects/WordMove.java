package objects;

import pt.iscte.poo.utils.Point2D;

public class WordMove extends PropertyWord {

    /**
     * Cria uma WordMove na posicao indicada.
     * @param position posicao na grid
     */
    public WordMove(Point2D position) {
        super(position);
    }

    @Override
    public Property getProperty() {
        return Property.MOVE;
    }
    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "word-move";
    }
}
