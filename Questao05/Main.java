package Questao05;

public class Main {
    public static void main(String[] args) {
        // Cria os handlers
        DebugHandler debug = new DebugHandler();
        InfoHandler info = new InfoHandler();
        WarningHandler warning = new WarningHandler();
        ErrorHandler error = new ErrorHandler();

        // Monta a cadeia
        debug.setProximo(info);
        info.setProximo(warning);
        warning.setProximo(error);

        // Testa logs
        debug.processar(new LogMessage("DEBUG", "Processo iniciado"));
        debug.processar(new LogMessage("INFO", "Conexão estabelecida"));
        debug.processar(new LogMessage("WARNING", "Memória alta"));
        debug.processar(new LogMessage("ERROR", "Falha no servidor"));

        // Mostra logs INFO
        System.out.println("\nLogs INFO armazenados:");
        for (LogMessage log : info.getLogsInfo())
            System.out.println(log.timestamp + " - " + log.mensagem);
    }
}