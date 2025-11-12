package Questao05;

import java.util.ArrayList;
import java.util.List;

class InfoHandler extends BaseHandler {
    private List<LogMessage> logsInfo = new ArrayList<>();

    public void processar(LogMessage log) {
        if (log.nivel.equalsIgnoreCase("INFO")) {
            logsInfo.add(log);
            System.out.println("[INFO] Log armazenado: " + log.mensagem);
        } else passarProximo(log);
    }

    public List<LogMessage> getLogsInfo() {
        return logsInfo;
    }
}