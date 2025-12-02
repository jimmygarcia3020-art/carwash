package com.elva.carwash.dto;

public class AsignarClienteDTO {
    private Integer idCarro;
    private Integer idCliente;

    public AsignarClienteDTO(Integer idCarro, Integer idCliente) {
        this.idCarro = idCarro;
        this.idCliente = idCliente;
    }

    public Integer getIdCarro() {
        return idCarro;
    }

    public void setIdCarro(Integer idCarro) {
        this.idCarro = idCarro;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }
}
