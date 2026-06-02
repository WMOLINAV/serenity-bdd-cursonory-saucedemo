package com.serenity.cursoNory.saucedemo.tasks;

import com.serenity.cursoNory.saucedemo.ui.LoginPage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IngresarCredencialesTask implements Task {

    public static IngresarCredencialesTask incorrectas() {
        return instrumented(IngresarCredencialesTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue("usuarioFalso").into(LoginPage.USERNAME),
                Enter.theValue("claveFalsa").into(LoginPage.PASSWORD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}