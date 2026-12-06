package pt.iscte.poo.score;

import java.time.Duration;

public class LevelScore {

    public static final String LINE_TYPE = "1";

    private final String gameUUID;
    private final Duration time;
    private final int level;
    private final int moves;
    private final int restarts;

    /**
     * Cria o resultado de um nivel.
     * @param gameUUID identificador do jogo a que o resultado pertence
     * @param level numero do nivel
     * @param time tempo gasto no nivel
     * @param moves movimentos feitos no nivel
     * @param restarts numero de reinicios do nivel
     */
    public LevelScore(String gameUUID, int level, Duration time, int moves, int restarts) {
        this.gameUUID = gameUUID;
        this.level = level;
        this.time = time;
        this.moves = moves;
        this.restarts = restarts;
    }

    /**
     * Devolve o identificador do jogo a que este resultado pertence.
     * @return identificador do jogo
     */
    public String getGameUUID() {
        return gameUUID;
    }

    /**
     * Devolve o numero de reinicios feitos neste nivel.
     * @return numero de reinicios
     */
    public int getRestarts() {
        return restarts;
    }

    /**
     * Constroi a linha deste resultado para o ficheiro de pontuacoes.
     * @return linha no formato 1;uuid;nivel;tempoMs;movimentos;reinicios
     */
    public String line()  {
        return LINE_TYPE + ";" + this.gameUUID + ";" + this.level + ";" + time.toMillis() + ";" + moves + ";" + restarts;
    }

    /**
     * Cria um resultado de nivel a partir de uma linha do ficheiro
     * (formato 1;uuid;nivel;tempoMs;movimentos;reinicios).
     * @param fields campos da linha, ja separados por ';'
     * @return o resultado lido
     * @throws IllegalArgumentException se a linha nao tiver o formato esperado
     */
    public static LevelScore fromFields(String[] fields) {
        if (fields.length != 6 || !fields[0].equals(LINE_TYPE))
            throw new IllegalArgumentException("linha de nivel invalida");
        return new LevelScore(fields[1],
                Integer.parseInt(fields[2]),
                Duration.ofMillis(Long.parseLong(fields[3])),
                Integer.parseInt(fields[4]),
                Integer.parseInt(fields[5]));
    }
}