package pt.iscte.poo.score;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;

public class Score implements Comparable<Score> {

    public static final String LINE_TYPE = "0";

    private static final String SCORE_DIR = "score";
    private static final String SCORE_FILE = "highscores.txt";
    private static final int TOP = 10;

    private final ArrayList<LevelScore> levelScores;
    private final String gameUUID;
    private final int totalMoves;
    private final Duration time;

    /**
     * Cria o resultado de um jogo completo.
     * @param gameUUID identificador do jogo
     * @param levelScores resultados de cada nivel
     * @param totalMoves total de movimentos do jogo
     * @param time tempo total do jogo
     */
    public Score(String gameUUID, ArrayList<LevelScore> levelScores, int totalMoves, Duration time) {
        this.gameUUID = gameUUID;
        this.levelScores = levelScores;
        this.totalMoves = totalMoves;
        this.time = time;
    }

    /**
     * Ordena do melhor para o pior: menor tempo primeiro e, em caso de empate, menos movimentos.
     * @param other outro jogo a comparar
     * @return negativo, zero ou positivo, conforme este jogo seja melhor, igual ou pior
     */
    @Override
    public int compareTo(Score other) {
        int byTime = time.compareTo(other.time);
        if (byTime != 0)
            return byTime;
        return Integer.compare(totalMoves, other.totalMoves);
    }

    /**
     * Constroi a linha deste jogo para o ficheiro de pontuacoes.
     * @return linha no formato 0;uuid;tempoMs;movimentos;reinicios
     */
    public String line(){
        return LINE_TYPE + ";" + gameUUID + ";" + time.toMillis() + ";" + totalMoves + ";" + getTotalRestarts();
    }

    /**
     * Devolve os resultados de cada nivel deste jogo.
     * @return lista de resultados por nivel
     */
    public ArrayList<LevelScore> getLevelScores() {
        return levelScores;
    }

    /**
     * Soma os reinicios de todos os niveis.
     * @return total de reinicios
     */
    private int getTotalRestarts() {
        return levelScores.stream()
                .mapToInt(LevelScore::getRestarts)
                .sum();
    }


    /**
     * Devolve o caminho do ficheiro de pontuacoes.
     * @return caminho de score/highscores.txt
     */
    private static Path scoreFile() {
        return Path.of(SCORE_DIR, SCORE_FILE);
    }


    /**
     * Acrescenta um jogo as pontuacoes e guarda no ficheiro apenas os 10 melhores.
     * @param score jogo a guardar
     * @throws IOException se o ficheiro nao puder ser lido ou escrito
     */
    public static void write(Score score) throws IOException {
        List<Score> all = new ArrayList<>(readAll());
        all.add(score);
        List<Score> best = all.stream()
                .sorted()
                .limit(TOP)
                .toList();

        Files.createDirectories(scoreFile().getParent());
        try (PrintWriter out = new PrintWriter(new FileWriter(scoreFile().toFile()))) {
            for (Score s : best) {
                out.println(s.line());
                for (LevelScore lvl : s.getLevelScores())
                    out.println(lvl.line());
            }
        }
    }
    /**
     * Le todos os jogos guardados no ficheiro de pontuacoes.
     * Linhas mal formadas sao ignoradas; se o ficheiro nao existir devolve uma lista vazia.
     * @return jogos guardados, pela ordem do ficheiro
     * @throws IOException se o ficheiro existir mas nao puder ser lido
     */
    public static List<Score> readAll() throws IOException {
        List<Score> scores = new ArrayList<>();
        if (!Files.exists(scoreFile()))
            return scores;


        Map<String, ArrayList<LevelScore>> levelsByGame = new HashMap<>();
        List<String[]> gameLines = new ArrayList<>();

        try (BufferedReader in = new BufferedReader(new FileReader(scoreFile().toFile()))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] fields = line.trim().split(";");
                try {
                    if (fields[0].equals(LINE_TYPE)) {
                        if (fields.length != 5)
                            throw new IllegalArgumentException("linha de jogo invalida");
                        gameLines.add(fields);
                    } else if (fields[0].equals(LevelScore.LINE_TYPE)) {
                        LevelScore lvl = LevelScore.fromFields(fields);
                        levelsByGame.computeIfAbsent(lvl.getGameUUID(), k -> new ArrayList<>()).add(lvl);
                    }
                } catch (IllegalArgumentException e) {
                    System.err.println("Linha de pontuacao ignorada: " + line);
                }
            }
        }

        for (String[] f : gameLines) {
            try {
                scores.add(new Score(f[1],
                        levelsByGame.getOrDefault(f[1], new ArrayList<>()),
                        Integer.parseInt(f[3]),
                        Duration.ofMillis(Long.parseLong(f[2]))));
            } catch (NumberFormatException e) {
                System.err.println("Linha de pontuacao ignorada: " + String.join(";", f));
            }
        }
        return scores;
    }

    /**
     * Le o ficheiro e constroi a tabela dos 10 melhores jogos, pronta a mostrar.
     * @return texto da tabela, ou uma mensagem de erro se o ficheiro nao puder ser lido
     */
    public static String read() {
        List<Score> best;
        try {
            best = top();
        } catch (IOException e) {
            return "Nao foi possivel ler as pontuacoes: " + e.getMessage();
        }
        if (best.isEmpty())
            return "Ainda nao ha pontuacoes.";

        StringBuilder sb = new StringBuilder("Top " + TOP + " (tempo, depois movimentos)\n\n");
        int pos = 1;
        for (Score s : best) {
            sb.append(String.format("%2d. %s  -  %d movimentos  -  %d reinicios  (jogo %s)%n",
                    pos++, format(s.time), s.totalMoves, s.getTotalRestarts(), s.gameUUID.substring(0, 8)));
        }
        return sb.toString();
    }

    /**
     * Devolve os melhores jogos de sempre, ja ordenados.
     * @return ate 10 jogos, do melhor para o pior
     * @throws IOException se o ficheiro existir mas nao puder ser lido
     */
    public static List<Score> top() throws IOException {
        return readAll().stream()
                .sorted()
                .limit(TOP)
                .toList();
    }

    /**
     * Formata um tempo como minutos, segundos e milissegundos.
     * @param d duracao a formatar
     * @return texto no formato mm:ss.SSS
     */
    private static String format(Duration d) {
        return String.format("%02d:%02d.%03d", d.toMinutes(), d.toSecondsPart(), d.toMillisPart());
    }

}