package Questao05;

import java.time.LocalDateTime;

class LogMessage {
    String nivel;
    String mensagem;
    LocalDateTime timestamp = LocalDateTime.now();

    LogMessage(String nivel, String mensagem) {
        this.nivel = nivel;
        this.mensagem = mensagem;
    }
}
