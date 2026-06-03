package com.serenity.cursoNory.saucedemo.tasks;

import com.serenity.cursoNory.saucedemo.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IngresarCredencialesDynamicTask implements Task {

    private String usuario;
    private String password;

    //constructor
    public IngresarCredencialesDynamicTask (String usuario, String password) {
        this.usuario=usuario;
        this.password=password;
    }
    // ✅ Método con()
    public static IngresarCredencialesDynamicTask  con(String usuario, String password) {
        return instrumented(IngresarCredencialesDynamicTask.class, usuario, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(LoginPage.USERNAME),
                Enter.theValue(password).into(LoginPage.PASSWORD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );

    }
}
