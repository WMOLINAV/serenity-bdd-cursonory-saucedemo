package com.serenity.cursoNory.saucedemo.questions;

import com.serenity.cursoNory.saucedemo.ui.PaginaInventario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class InventarioVisible implements Question <Boolean> {

 public static InventarioVisible isDisplayed () {
     return new InventarioVisible ();

 }

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaInventario.TITULO_PRODUCTOS.resolveFor(actor).isVisible();
    }
}
