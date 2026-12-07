/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade;

/**
 *
 * @author 15644256650
 */
public class AvaliacaoFisica {
    private Integer codAvaliacaoFisica;
    private String nomePaciente;
    private Double pesoPaciente;
    private Double alturaPaciente;
    private Double imcPaciente;
    private String historicoPaciente;
    private String atividadeDesPaciente;
    // Relação entre avaliacaoFisica e cliente para a FK
    private Cliente cliente = new Cliente();

    public Integer getCodAvaliacaoFisica() {
        return codAvaliacaoFisica;
    }

    public void setCodAvaliacaoFisica(Integer codAvaliacaoFisica) {
        this.codAvaliacaoFisica = codAvaliacaoFisica;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public Double getPesoPaciente() {
        return pesoPaciente;
    }

    public void setPesoPaciente(Double pesoPaciente) {
        this.pesoPaciente = pesoPaciente;
    }

    public Double getAlturaPaciente() {
        return alturaPaciente;
    }

    public void setAlturaPaciente(Double alturaPaciente) {
        this.alturaPaciente = alturaPaciente;
    }

    public Double getImcPaciente() {
        return imcPaciente;
    }

    public void setImcPaciente(Double imcPaciente) {
        this.imcPaciente = imcPaciente;
    }

    public String getHistoricoPaciente() {
        return historicoPaciente;
    }

    public void setHistoricoPaciente(String historicoPaciente) {
        this.historicoPaciente = historicoPaciente;
    }

    public String getAtividadeDesPaciente() {
        return atividadeDesPaciente;
    }

    public void setAtividadeDesPaciente(String atividadeDescPaciente) {
        this.atividadeDesPaciente = atividadeDescPaciente;
    }
    
     public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
