
package com.serenity.cursoNory.saucedemo.questions;

import com.serenity.cursoNory.saucedemo.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class LoginErrorVisible implements Question<Boolean> {

    public static LoginErrorVisible isDisplayed() {
        return new LoginErrorVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginPage.ERROR_MESSAGE.resolveFor(actor).isVisible();
    }
}
