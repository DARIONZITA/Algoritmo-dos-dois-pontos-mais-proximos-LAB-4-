/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab4;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.DoubleSummaryStatistics;
import java.util.List;
/**
 *
 * @author DELL
 */
public class LAB4 {

    private static final String SEPARADOR = "=".repeat(80);
    private static final String LINHA = "-".repeat(80);

    public static void main(String[] args) {
        System.out.println(SEPARADOR);
        System.out.println("   SPACE CORP - BUSCA POR COLISOES VIRTUAIS");
        System.out.println("   Instituto Superior Politecnico de Tecnologias e Ciencias");
        System.out.println("   Analise de Algoritmos - 2025/2026");
        System.out.println(SEPARADOR);
        System.out.println();

        String inputPath = args.length > 0 ? args[0] : "sat_coords.csv";
        String outputPath = args.length > 1 ? args[1] : "closest_pair.txt";

        try {
            System.out.println("[INFO] A carregar dados de: " + inputPath);
            SpaceDataReader reader = new SpaceDataReader(inputPath);
            List<Point> pontos = reader.lerPontos();

            if (pontos.size() < 2) {
                System.err.println("[ERRO] O ficheiro nao contem pontos suficientes.");
                System.exit(1);
            }

            System.out.println("[OK] Dados carregados com sucesso!");
            System.out.println("  - Numero total de pontos: " + pontos.size());
            System.out.println();

            exibirEstatisticas(pontos);

            System.out.println(LINHA);
            System.out.println("[PROCESSANDO] A executar algoritmo de par mais proximo...");
            System.out.println(LINHA);

            ClosestPairSolver solver = new ClosestPairSolver();
            ClosestPairResult result = solver.solve(pontos);

            System.out.println();
            exibirResultados(result);
            exibirMetricas(result, pontos.size());

            exportarResultado(outputPath, inputPath, pontos.size(), result);

            System.out.println();
            System.out.println(SEPARADOR);
            System.out.println("[SUCESSO] Resultado guardado em: " + outputPath);
            System.out.println(SEPARADOR);

        } catch (IOException e) {
            System.err.println("[ERRO] Erro ao ler o ficheiro: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("[ERRO] Erro inesperado: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void exibirEstatisticas(List<Point> pontos) {
        DoubleSummaryStatistics statsX = pontos.stream().mapToDouble(Point::getX).summaryStatistics();
        DoubleSummaryStatistics statsY = pontos.stream().mapToDouble(Point::getY).summaryStatistics();

        System.out.println("ESTATISTICAS DOS DADOS DE ENTRADA:");
        System.out.println(LINHA);
        System.out.printf("  X: Min=%.6f | Max=%.6f | Medio=%.6f%n",
            statsX.getMin(), statsX.getMax(), statsX.getAverage());
        System.out.printf("  Y: Min=%.6f | Max=%.6f | Medio=%.6f%n",
            statsY.getMin(), statsY.getMax(), statsY.getAverage());
        System.out.println();
    }

    private static void exibirResultados(ClosestPairResult result) {
        Point a = result.getPointA();
        Point b = result.getPointB();

        System.out.println(SEPARADOR);
        System.out.println("RESULTADOS - PAR MAIS PROXIMO:");
        System.out.println(SEPARADOR);
        System.out.printf("  Ponto A: ID=%s | X=%.6f | Y=%.6f%n", a.getId(), a.getX(), a.getY());
        System.out.printf("  Ponto B: ID=%s | X=%.6f | Y=%.6f%n", b.getId(), b.getX(), b.getY());
        System.out.printf("  Distancia Minima: %.10f%n", result.getDistance());
        System.out.println(SEPARADOR);
    }

    private static void exibirMetricas(ClosestPairResult result, int totalPontos) {
        System.out.println();
        System.out.println("METRICAS DE DESEMPENHO COMPUTACIONAL:");
        System.out.println(LINHA);
        System.out.printf("  - Tempo de Execucao: %.2f ms (%.6f segundos)%n",
            result.getExecutionTimeMs(), result.getExecutionTimeMs() / 1000.0);
        System.out.printf("  - Memoria Utilizada: %.2f MB%n", result.getMemoryUsedMB());
        System.out.printf("  - Comparacoes Realizadas: %d%n", result.getComparisons());
        System.out.printf("  - Numero de Pontos: %d%n", totalPontos);

        Runtime runtime = Runtime.getRuntime();
        System.out.println();
        System.out.println("INFORMACOES DO SISTEMA:");
        System.out.println(LINHA);
        System.out.printf("  - Processadores Disponiveis: %d%n", runtime.availableProcessors());
        System.out.printf("  - Memoria Total JVM: %.2f MB%n", runtime.totalMemory() / (1024.0 * 1024.0));
        System.out.printf("  - Memoria Livre JVM: %.2f MB%n", runtime.freeMemory() / (1024.0 * 1024.0));
        System.out.printf("  - Memoria Maxima JVM: %.2f MB%n", runtime.maxMemory() / (1024.0 * 1024.0));
        System.out.printf("  - Versao Java: %s%n", System.getProperty("java.version"));
        System.out.printf("  - Sistema Operacional: %s %s%n",
            System.getProperty("os.name"), System.getProperty("os.arch"));
    }

    private static void exportarResultado(String outputPath, String inputPath, int totalPontos, ClosestPairResult result) throws IOException {
        Point a = result.getPointA();
        Point b = result.getPointB();
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("SPACE CORP - RESULTADO DO PAR MAIS PROXIMO");
            writer.newLine();
            writer.write("Data/Hora: " + dataHora);
            writer.newLine();
            writer.write("Ficheiro de Entrada: " + inputPath);
            writer.newLine();
            writer.write("Total de Pontos: " + totalPontos);
            writer.newLine();
            writer.newLine();
            writer.write("Ponto A: ID=" + a.getId() + " | X=" + format(a.getX()) + " | Y=" + format(a.getY()));
            writer.newLine();
            writer.write("Ponto B: ID=" + b.getId() + " | X=" + format(b.getX()) + " | Y=" + format(b.getY()));
            writer.newLine();
            writer.write("Distancia Minima: " + format(result.getDistance()));
            writer.newLine();
            writer.write("Comparacoes: " + result.getComparisons());
            writer.newLine();
            writer.write("Tempo (ms): " + String.format("%.2f", result.getExecutionTimeMs()));
            writer.newLine();
            writer.write("Memoria (MB): " + String.format("%.2f", result.getMemoryUsedMB()));
            writer.newLine();
        }
    }

    private static String format(double valor) {
        return String.format("%.10f", valor);
    }
    
}
