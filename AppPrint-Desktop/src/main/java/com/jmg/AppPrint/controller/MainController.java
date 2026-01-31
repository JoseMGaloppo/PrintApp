package com.jmg.AppPrint.controller;

import com.jmg.AppPrint.model.PrintService;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import org.springframework.stereotype.Controller;

@Controller
public class MainController {


    private PrintService printService;

    @FXML private Button btnFot;
    @FXML private Button btnSettings;
    @FXML private Button btnLib;

    public MainController(PrintService printService) {
        this.printService = printService;
    }

    @FXML
    public void initialize() {
        btnFot.setOnAction(this::pressButton);
        btnSettings.setOnAction(e -> System.out.println("Setting have not configured yet"));
        btnLib.setOnAction(e -> System.out.println("Libreria have not configured yet"));
    }

    private void pressButton(ActionEvent actionEvent) {
        printService.print();
        System.out.println(actionEvent.getSource());
    }


}
