package com.jmg.AppPrint.model;

import javafx.beans.property.StringProperty;

public class Order {

    private final StringProperty id;
    private final StringProperty cliente;
    private final StringProperty nombreArchivo;
    private final StringProperty estado;

    public Order(StringProperty id, StringProperty cliente, StringProperty nombreArchivo, StringProperty estado) {
        this.id = id;
        this.cliente = cliente;
        this.nombreArchivo = nombreArchivo;
        this.estado = estado;
    }

    public String getId() {
        return id.get();
    }

    public StringProperty idProperty() {
        return id;
    }

    public String getCliente() {
        return cliente.get();
    }

    public StringProperty clienteProperty() {
        return cliente;
    }

    public String getNombreArchivo() {
        return nombreArchivo.get();
    }

    public StringProperty nombreArchivoProperty() {
        return nombreArchivo;
    }

    public String getEstado() {
        return estado.get();
    }

    public StringProperty estadoProperty() {
        return estado;
    }



}
