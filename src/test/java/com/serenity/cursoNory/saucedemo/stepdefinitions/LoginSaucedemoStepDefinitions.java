package com.serenity.cursoNory.saucedemo.stepdefinitions;

import com.serenity.cursoNory.saucedemo.questions.InventarioVisible;
import com.serenity.cursoNory.saucedemo.questions.LoginErrorVisible;
import com.serenity.cursoNory.saucedemo.questions.LoginPageVisible;
import com.serenity.cursoNory.saucedemo.tasks.AbrirPagina;
import com.serenity.cursoNory.saucedemo.tasks.IngresarCredencialesDynamicTask;
import com.serenity.cursoNory.saucedemo.tasks.IngresarCredencialesTask;
import com.serenity.cursoNory.saucedemo.ui.PaginaInventario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;

import static org.hamcrest.Matchers.is;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class LoginSaucedemoStepDefinitions {


    @Managed(driver="chrome")
    WebDriver navegador;

    Actor usuario;


    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Usuario")
                .can(BrowseTheWeb.with(navegador));
    }



    @Given("que el usuario accede a la página web de Swag Labs")
    public void usuarioAccedePagina() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPagina.saucedemo()
        );
    }

    @When("la página de login se carga correctamente")
        public void cargaPaginaLogin () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        LoginPageVisible.isDisplayed(),
                        is(true)
                )
        );

    }
    @Then("el usuario debería visualizar el título Swag Labs en pantalla")
    public void visualizarTituloSwagLabs () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        LoginPageVisible.isDisplayed(),
                        is(true)
                )
        );
    }
    @Given("que el usuario accede a la página web de Swag Labs1")
    public void usuarioIngresePagina () {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPagina.saucedemo()
        );
    }

    @When("el usuario ingresa credenciales incorrectas en el formulario de login")
    public void ingresarCredenciales() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IngresarCredencialesTask.incorrectas()
        );
    }

    @Then("el usuario debería visualizar un mensaje de error de autenticación")
    public void validarError() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        LoginErrorVisible.isDisplayed(),
                        is(true)
                )
        );
    }


    @Given("que el usuario abre la página de Swag Labs")
    public void abrirPaginaSwagLabs () {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPagina.saucedemo()
        );
    }

    @When("el usuario ingresa el usuario {string} y contrasena {string}")
    public void usuarioIngresaContrasena (String usuario, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IngresarCredencialesDynamicTask.con(usuario,password)

        );

    }

    @Then("el usuario debería visualizar el listado de productos")
    public void visualizarListaProductos() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        InventarioVisible.isDisplayed(),
                        is(true)
                )
        );

    }

    @Given("que el usuario abre la página de Swag Labs2")
    public void abrirPaginaSwagLabs2 () {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPagina.saucedemo()
        );
    }

    @When("el usuario realiza el login con {string} y {string}")
    public void usuarioRealizaLogin (String usuario, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IngresarCredencialesDynamicTask.con(usuario,password)
        );


    }
     // versión inicial con if
    /*
    @Then("el usuario debería visualizar el {string}")
    public void validarResultado (String resultado){
        if (resultado.equals("listado productos")) {
            OnStage.theActorInTheSpotlight().should(
                    seeThat(
                            InventarioVisible.isDisplayed(),
                            is(true)
                    )
            );
        } else if (resultado.equals("error")) {
            OnStage.theActorInTheSpotlight().should(
                    seeThat(
                            LoginPageVisible.isDisplayed(),
                            is(true)
                    )
            );

        }
    }*/


@Then("el usuario debería visualizar el {string}")
public void validarResultado (String resultado){
    switch (resultado) {
        case "listado productos":
            OnStage.theActorInTheSpotlight().should(
                    seeThat(InventarioVisible.isDisplayed(), is(true))
            );
            break;

        case "error":
            OnStage.theActorInTheSpotlight().should(
                    seeThat(LoginPageVisible.isDisplayed(), is(true))
            );
            break;

    }
}



}
