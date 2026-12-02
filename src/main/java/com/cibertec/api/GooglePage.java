package com.cibertec.api;

import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

public class GooglePage extends PageObject {

    private final By txtBuscar = By.name("q");

    private String titulo;

    public void abrirPaginaGoogle() {
        openUrl("https://www.google.com");
    }

    public void obtenerTitulo() {
        $(txtBuscar).waitUntilVisible();
        titulo = getTitle();
    }

    public void validarTitulo(String textoEsperado) {
        assertThat(titulo).contains(textoEsperado);
    }

    public void mostrarResultado() {
        System.out.println("Título obtenido: " + titulo);
    }

    public void cerrarNavegador() {
        ThucydidesWebDriverSupport.closeAllDrivers();
    }

}
