package objects;

import pt.iscte.poo.utils.Direction;

/**
 * Elementos que reagem quando o jogador se move (p.e. o Ghost).
 */
public interface PlayerMoveListener {

    /**
     * Chamado pelo motor de jogo depois de o jogador se mover com sucesso.
     * @param d direcao em que o jogador se moveu
     */
    void onPlayerMove(Direction d);

}