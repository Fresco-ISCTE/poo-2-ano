package objects;

import pt.iscte.poo.utils.Point2D;

public class Baba extends GameCharacter {

    /**
     * Cria a Baba numa posicao, virada para uma direcao.
     * @param position posicao inicial
     * @param direction letra da direcao inicial (u, r, d ou l)
     */
    public Baba(Point2D position, String direction) {
        super(position, LAYER_CHARACTER, direction);
    }

    /**
     * Devolve o nome da imagem, que depende da direcao (baba-u, baba-r, ...).
     * @return nome da imagem
     */
    @Override
    public String getName() {
        return "baba-" + super.getDirection();
    }


    /**
     * A Baba nao e removida pela explosao: a bomba marca o nivel como perdido
     * e o motor de jogo reinicia o nivel.
     */
    @Override
    public void onExplosion() {
    }
}