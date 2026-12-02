package com.cibertec.api.steps;

import com.cibertec.api.GooglePage;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleTituloStep {

    GooglePage googlePage;

    @Given("que abro la página")
    public void abrirPagina() {
        googlePage.abrirPaginaGoogle();
    }

    @When("obtengo el título de la página")
    public void obtenerTitulo() {
        googlePage.obtenerTitulo();
    }

    @Then("el título debe contener el texto {string}")
    public void validarTitulo(String textoEsperado) {
        googlePage.validarTitulo(textoEsperado);
    }

    @And("muestro el resultado en consola")
    public void mostrarResultado() {
        googlePage.mostrarResultado();
    }

    @And("cierro el navegador")
    public void cerrarNavegador() {
        googlePage.cerrarNavegador();
    }

    @After
    public void cierreDeSeguridad() {
        googlePage.cerrarNavegador();
    }
}
