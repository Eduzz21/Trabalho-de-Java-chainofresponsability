package Questao05;

import java.io.FileWriter;
import java.io.IOException;

class WarningHandler extends BaseHandler {
    public void processar(LogMessage log) {
        if (log.nivel.equalsIgnoreCase("WARNING")) {
            try (FileWriter fw = new FileWriter("logs_warning.txt", true)) {
                fw.write("[WARNING] " + log.timestamp + " - " + log.mensagem + "\n");
                System.out.println("[WARNING] Gravado em arquivo");
            } catch (IOException e) {
                System.out.println("Erro ao salvar log: " + e.getMessage());
            }
        } else passarProximo(log);
    }
}