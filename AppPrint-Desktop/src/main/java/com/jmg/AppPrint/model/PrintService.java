package com.jmg.AppPrint.model;

import org.springframework.stereotype.Service;

@Service
public class PrintService {
    public PrintService() {
        System.out.println("Servicio creado...");
    }

    public void print() {
        System.out.println("Imprimiendo...");
    }
}
