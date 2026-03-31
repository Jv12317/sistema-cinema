package br.com.cinema.model;

import java.util.Date;

public class Sessao {

    private Integer fkIdProgramacao;
    private Date dataHora;
    private Integer ingressosVendidos;

    public Sessao() {
    }

    public Sessao(Integer fkIdProgramacao, Date dataHora, Integer ingressosVendidos) {
        this.fkIdProgramacao = fkIdProgramacao;
        this.dataHora = dataHora;
        this.ingressosVendidos = ingressosVendidos;
    }

    public Integer getFkIdProgramacao() {
        return fkIdProgramacao;
    }

    public void setFkIdProgramacao(Integer fkIdProgramacao) {
        this.fkIdProgramacao = fkIdProgramacao;
    }

    public Date getDataHora() {
        return dataHora;
    }

    public void setDataHora(Date dataHora) {
        this.dataHora = dataHora;
    }

    public Integer getIngressosVendidos() {
        return ingressosVendidos;
    }

    public void setIngressosVendidos(Integer ingressosVendidos) {
        this.ingressosVendidos = ingressosVendidos;
    }
}