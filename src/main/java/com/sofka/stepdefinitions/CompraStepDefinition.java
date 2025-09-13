package com.sofka.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.GivenWhenThen;
import org.openqa.selenium.WebDriver;

import com.sofka.questions.validationQuestion;
import com.sofka.tasks.ComprasTask;

import static org.hamcrest.Matchers.is;


public class CompraStepDefinition {
    @Managed
    WebDriver driver;

    private Actor usuario;
    @Before
    public void setUp() {
        usuario = Actor.named("Usuario");
        usuario.can(BrowseTheWeb.with(driver));
    }

    @Given("que abre la aplicación")
    public void que_abre_la_aplicacion() {
        // Lógica para abrir la aplicación como el usuario
        System.out.println(usuario + " abre la aplicación");
        usuario.attemptsTo(
            Open.url("https://www.saucedemo.com/")
        );
    }

    @When("ingresa credenciales válidas")
    public void ingresa_credenciales_validas() {
        // Lógica para ingresar credenciales válidas
        System.out.println("Ingresa credenciales válidas");
        usuario.attemptsTo(
            ComprasTask.withCredentials("standard_user", "secret_sauce")
        );
        
    }
    @When("selecciona dos producto")
    public void selecciona_dos_producto() {
        // Lógica para seleccionar dos productos
        System.out.println("Selecciona dos productos");
        usuario.attemptsTo(
            ComprasTask.select2Products()
        );
    }
    @When("completa el formulario de compra")
    public void completa_el_formulario_de_compra() {
        // Lógica para completar el formulario de compra
        System.out.println("Completa el formulario de compra");
        usuario.attemptsTo(
            ComprasTask.completForm("Juan", "Perez", "12345")
        );
    }
    @Then("debería ver el mensaje de confirmación {string}")
    public void deberia_ver_el_mensaje_de_confirmacion(String mensajeEsperado) {
        // Lógica para verificar el mensaje de confirmación
        System.out.println("Debería ver el mensaje de confirmación " + mensajeEsperado);
        usuario.should(
            GivenWhenThen.seeThat(validationQuestion.sonVisibles(), is(true))
        );
    }

    
}
