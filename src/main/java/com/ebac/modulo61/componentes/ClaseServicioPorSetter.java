package com.ebac.modulo61.componentes;

public class ClaseServicioPorSetter {

    private ClaseModelo claseModelo;

    public void ejecutarTarea() {
        String elementoPorId = claseModelo.getElementoPorId(2);
        System.out.println("Elemento recibido: " + elementoPorId);
    }

    public void setClaseModelo(ClaseModelo claseModelo) {
        this.claseModelo = claseModelo;
    }
}
