package com.jmg.AppPrint.controller;

import com.jmg.AppPrint.model.Order;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.springframework.stereotype.Service;

@Service
public class OrderController {

    @FXML
    private TableView<Order> tablaPedidos;
    @FXML private TableColumn<Order, String> colId;
    @FXML private TableColumn<Order, String> colCliente;
    @FXML private TableColumn<Order, String> colArchivo;
    @FXML private TableColumn<Order, String> colEstado;

    public OrderController() {
        System.out.println("OrderController creado...");
    }


}
