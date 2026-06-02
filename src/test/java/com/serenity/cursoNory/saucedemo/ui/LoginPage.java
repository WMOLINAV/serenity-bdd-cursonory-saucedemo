package com.serenity.cursoNory.saucedemo.ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("titulo Swag Labs").located(By.className("login_logo"));

    public static final Target USERNAME = Target.the("campo username").located(By.id("user-name"));

    public static final Target PASSWORD = Target.the("campo password").located(By.id("password"));

    public static final Target LOGIN_BUTTON = Target.the("botón login").located(By.id("login-button"));
    public static final Target ERROR_MESSAGE = Target.the("mensaje de error").located(By.cssSelector("h3[data-test='error']"));


}
