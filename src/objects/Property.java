package objects;

/**
 * Propriedades que uma regra BOX IS ... pode dar a Box.
 */
public enum Property {
    /** A Box passa a ser objetivo do nivel. */
    WIN,
    /** A Box passa a poder ser empurrada. */
    MOVE,
    /** A Box passa a ser intransponivel. */
    STOP
}