package com.ebac.modulo61.interfaces;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("pentagono")
public class Pentagono implements Figura{
    @Override
    public void nombre() {
        System.out.println("La figura es un Pentagono.");
    }
}
