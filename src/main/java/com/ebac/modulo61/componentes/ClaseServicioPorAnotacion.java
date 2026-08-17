package com.ebac.modulo61.componentes;

import org.springframework.beans.factory.annotation.Autowired;

public class ClaseServicioPorAnotacion {
    @Autowired
    ClaseModelo claseModelo;

    public void ejecucionTarea() {
        String elementoPorId = claseModelo.getElementoPorId(5);
        System.out.println("Elemento recibido por anotacion: " + elementoPorId);
    }
}
