package com.ebac.modulo61.interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FiguraService {

    @Autowired
    @Qualifier("cuadrado")
    Figura figura1;

    @Autowired
    @Qualifier("pentagono")
    Figura figura2;

    public void imprimirNombre1() {
        figura1.nombre();
    }

    public void imprimirNombre2() {
        figura2.nombre();
    }
}
