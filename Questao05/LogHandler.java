package Questao05;

interface LogHandler {
    void processar(LogMessage log);
    void setProximo(LogHandler proximo);
}