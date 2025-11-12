package Questao05;

abstract class BaseHandler implements LogHandler {
    protected LogHandler proximo;

    public void setProximo(LogHandler proximo) {
        this.proximo = proximo;
    }

    protected void passarProximo(LogMessage log) {
        if (proximo != null) proximo.processar(log);
    }
}