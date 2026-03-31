package br.com.cinema.model;

import java.util.Date;

public class Programacao {

    private Integer idProgramacao;
    private Integer fkIdFilme;
    private Integer fkIdSala;
    private Date periodoExibicaoInicial;
    private Date periodoExibicaoFinal;

    public Programacao() {
    }

    public Programacao(Integer idProgramacao, Integer fkIdFilme, Integer fkIdSala, Date periodoExibicaoInicial, Date periodoExibicaoFinal) {
        this.idProgramacao = idProgramacao;
        this.fkIdFilme = fkIdFilme;
        this.fkIdSala = fkIdSala;
        this.periodoExibicaoInicial = periodoExibicaoInicial;
        this.periodoExibicaoFinal = periodoExibicaoFinal;
    }

    public Integer getIdProgramacao() {
        return idProgramacao;
    }

    public void setIdProgramacao(Integer idProgramacao) {
        this.idProgramacao = idProgramacao;
    }

    public Integer getFkIdFilme() {
        return fkIdFilme;
    }

    public void setFkIdFilme(Integer fkIdFilme) {
        this.fkIdFilme = fkIdFilme;
    }

    public Integer getFkIdSala() {
        return fkIdSala;
    }

    public void setFkIdSala(Integer fkIdSala) {
        this.fkIdSala = fkIdSala;
    }

    public Date getPeriodoExibicaoInicial() {
        return periodoExibicaoInicial;
    }

    public void setPeriodoExibicaoInicial(Date periodoExibicaoInicial) {
        this.periodoExibicaoInicial = periodoExibicaoInicial;
    }

    public Date getPeriodoExibicaoFinal() {
        return periodoExibicaoFinal;
    }

    public void setPeriodoExibicaoFinal(Date periodoExibicaoFinal) {
        this.periodoExibicaoFinal = periodoExibicaoFinal;
    }
}