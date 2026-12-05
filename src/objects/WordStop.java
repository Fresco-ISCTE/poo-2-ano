package objects;

import pt.iscte.poo.utils.Point2D;

public class WordStop extends PropertyWord {

    /**
     * Cria uma WordStop na posicao indicada.
     * @param position posicao na grid
     */
    public WordStop(Point2D position) {
        super(position);
    }

    /**
     * Devolve a propriedade representada por esta palavra.
     * @return Property.WIN
     */
    @Override
    public Property getProperty() {
        return Property.STOP;
    }
    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "word-stop";
    }
}
