package com.serenity.cursoNory.saucedemo.ui;


import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class PaginaInventario {
    public static final Target TITULO_PRODUCTOS =Target.the("titulo de prouctos").located(By.cssSelector("[data-test='title']"));
}
