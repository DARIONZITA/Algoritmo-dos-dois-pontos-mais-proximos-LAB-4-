/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
class SpaceDataReader {
    
    private final String filePath;

    public SpaceDataReader(String filePath) {
        this.filePath = filePath;
    }

    public List<Point> lerPontos() throws IOException {
        List<Point> pontos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String linha;
            int linhaNum = 0;
            long idSequencial = 1;

            while ((linha = br.readLine()) != null) {
                linhaNum++;
                linha = linha.trim();
                if (linha.isEmpty()) {
                    continue;
                }

                // Suportar separadores: vírgula, ponto e vírgula, tab, espaço
                String[] partes = linha.split("[,;\t\\s]+");
                if (partes.length < 2) {
                    continue;
                }

                // Detectar cabeçalho (não numérico) na primeira linha
                if (linhaNum == 1 && !ehNumero(partes[Math.min(1, partes.length - 1)])) {
                    continue;
                }

                try {
                    String id;
                    double x;
                    double y;

                    if (partes.length >= 3) {
                        id = partes[0];
                        x = Double.parseDouble(partes[1]);
                        y = Double.parseDouble(partes[2]);
                    } else {
                        id = String.valueOf(idSequencial);
                        x = Double.parseDouble(partes[0]);
                        y = Double.parseDouble(partes[1]);
                    }

                    pontos.add(new Point(id, x, y));
                    idSequencial++;
                } catch (NumberFormatException e) {
                    // Linha inválida, ignorar
                }
            }
        }

        return pontos;
    }

    private boolean ehNumero(String valor) {
        if (valor == null || valor.isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(valor);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
