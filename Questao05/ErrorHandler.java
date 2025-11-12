package Questao05;


class ErrorHandler extends BaseHandler {
    public void processar(LogMessage log) {
        if (log.nivel.equalsIgnoreCase("ERROR")) {
            System.out.println("[ERROR] " + log.timestamp + " - " + log.mensagem);
            System.out.println(">>> Notificação por e-mail enviada!");
        } else passarProximo(log);
    }
}
