package objects;

/**
 * Elementos que reagem a passagem do tempo (p.e. a Bomb com o rastilho aceso).
 */
public interface Tickable {

    /**
     * Chamado pelo motor de jogo a cada tick.
     */
    void onTick();
}