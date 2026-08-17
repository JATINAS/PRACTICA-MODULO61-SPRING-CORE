package com.ebac.modulo61.componentes;

public class ClaseServicioPorConstructor {
    private ClaseModelo claseModelo;

    public ClaseServicioPorConstructor(ClaseModelo claseModelo) {
        this.claseModelo = claseModelo;
    }

    public void ejecutarTarea() {
        String elementoPorId = claseModelo.getElementoPorId(2);
        System.out.println("Elemento recibido: " + elementoPorId);
    }
}
