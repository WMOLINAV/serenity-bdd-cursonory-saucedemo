package com.serenity.cursoNory.saucedemo.questions;
import com.serenity.cursoNory.saucedemo.ui.LoginPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class LoginPageVisible implements Question<Boolean> {

    public static LoginPageVisible isDisplayed() {
        return new LoginPageVisible();
    }


    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginPage.TITULO.resolveFor(actor).isVisible();
    }
}
