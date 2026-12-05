package objects;

import pt.iscte.poo.utils.Point2D;

public class WordWin extends PropertyWord {

    /**
     * Cria uma WordWin na posicao indicada.
     * @param position posicao na grid
     */
    public WordWin(Point2D position) {
        super(position);
    }

    /**
     * Devolve a propriedade representada por esta palavra.
     * @return Property.WIN
     */
    @Override
    public Property getProperty() {
        return Property.WIN;
    }

    /**
     * Devolve o nome da imagem.
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "word-win";
    }
}
