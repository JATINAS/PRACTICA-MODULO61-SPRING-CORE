package com.ebac.modulo61;

import com.ebac.modulo61.componentes.ClaseServicioPorAnotacion;
import com.ebac.modulo61.componentes.ClaseServicioPorConstructor;
import com.ebac.modulo61.componentes.ClaseServicioPorSetter;
import com.ebac.modulo61.interfaces.FiguraService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Contexto {
    public static void main(String[] args) {
        //ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        AnnotationConfigApplicationContext context1 = new AnnotationConfigApplicationContext();
        context1.scan("com.ebac.modulo61");
        context1.refresh();

        //ClaseServicioPorSetter beanPorSetter = (ClaseServicioPorSetter) context.getBean("claseServicioBeanPorSetter");
        //ClaseServicioPorConstructor beanPorConstructor = (ClaseServicioPorConstructor) context.getBean("claseServicioBeanPorConstructor");
        //ClaseServicioPorAnotacion beanPorAnotacion = (ClaseServicioPorAnotacion) context.getBean("claseServicioBeanPorAnotacion");

//        beanPorSetter.ejecutarTarea();
//        beanPorConstructor.ejecutarTarea();
//        beanPorAnotacion.ejecucionTarea();

        FiguraService figuraService = context1.getBean(FiguraService.class);
        figuraService.imprimirNombre1();
        figuraService.imprimirNombre2();
    }
}