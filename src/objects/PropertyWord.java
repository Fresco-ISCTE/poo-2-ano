package objects;

import pt.iscte.poo.utils.Point2D;

/**
 * Palavra que representa uma propriedade (WIN, MOVE, STOP),
 * usada no fim de uma frase BOX IS ...
 */
public abstract class PropertyWord extends Word {

    /**
     * Cria uma palavra de propriedade.
     * @param position posicao na grid
     */
    protected PropertyWord(Point2D position) {
        super(position, LAYER_WORD);
    }

    /**
     * Devolve a propriedade que esta palavra representa.
     * @return propriedade associada
     */
    public abstract Property getProperty();
}