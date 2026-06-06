package br.com.brunodelima.infra;

import java.time.LocalDateTime;

public class LogOperacao {

    private String operacao;
    private String entidade;
    private String descricao;
    private LocalDateTime dataHora;

    public LogOperacao(String operacao, String entidade, String descricao) {
        this.operacao = operacao;
        this.entidade = entidade;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();
    }

    public String getOperacao() { return operacao; }
    public String getEntidade() { return entidade; }
    public String getDescricao() { return descricao; }
    public LocalDateTime getDataHora() { return dataHora; }

    @Override
    public String toString() {
        return "[" + dataHora + "] " + operacao + " - " + entidade + ": " + descricao;
    }
}