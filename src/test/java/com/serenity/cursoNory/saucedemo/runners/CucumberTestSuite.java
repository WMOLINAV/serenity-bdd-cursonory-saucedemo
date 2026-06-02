package com.serenity.cursoNory.saucedemo.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;


@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.serenity.cursoNory.saucedemo.stepdefinitions"

        //tags = "@nuevo"


)
public class CucumberTestSuite {
}
