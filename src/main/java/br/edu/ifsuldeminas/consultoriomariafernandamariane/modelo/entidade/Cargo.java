/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade;

/**
 *
 * @author 15644256650
 */
public class Cargo {
    private Integer codCargo;
    private String nomeCargo, descCargo;
    private Integer cargaHorCargo;

    public Integer getCodCargo() {
        return codCargo;
    }

    public void setCodCargo(Integer codCargo) {
        this.codCargo = codCargo;
    }

    public String getNomeCargo() {
        return nomeCargo;
    }

    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }

    public String getDescCargo() {
        return descCargo;
    }

    public void setDescCargo(String descCargo) {
        this.descCargo = descCargo;
    }

    public Integer getCargaHorCargo() {
        return cargaHorCargo;
    }

    public void setCargaHorCargo(Integer cargaHorCargo) {
        this.cargaHorCargo = cargaHorCargo;
    }

   
    
}
