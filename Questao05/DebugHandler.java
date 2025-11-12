package Questao05;

class DebugHandler extends BaseHandler {
    public void processar(LogMessage log) {
        if (log.nivel.equalsIgnoreCase("DEBUG")) {
            System.out.println("[DEBUG] " + log.timestamp + " - " + log.mensagem);
        } else passarProximo(log);
    }
}