package com.elva.carwash.dto;

public class AsignarTrabajadorDTO {
    private Integer idCarro;
    private Integer idExterior;
    private Integer idInterior;

    public AsignarTrabajadorDTO() {}

    public AsignarTrabajadorDTO(Integer idCarro, Integer idExterior, Integer idInterior) {
        this.idCarro = idCarro;
        this.idExterior = idExterior;
        this.idInterior = idInterior;
    }

    public Integer getIdCarro() {
        return idCarro;
    }

    public void setIdCarro(Integer idCarro) {
        this.idCarro = idCarro;
    }

    public Integer getIdExterior() {
        return idExterior;
    }

    public void setIdExterior(Integer idExterior) {
        this.idExterior = idExterior;
    }

    public Integer getIdInterior() {
        return idInterior;
    }

    public void setIdInterior(Integer idInterior) {
        this.idInterior = idInterior;
    }
}
