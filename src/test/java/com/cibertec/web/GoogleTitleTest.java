package com.cibertec.web;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleTitleTest {

    @Test
    public void validarTituloPaginaPublica() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.google.com");

            String tituloActual = driver.getTitle();
            String textoEsperado = "Google";

            boolean contieneTexto = tituloActual != null && tituloActual.contains(textoEsperado);
            Assert.assertTrue(
                    "El título '" + tituloActual + "' no contiene '" + textoEsperado + "'",
                    contieneTexto
            );

            System.out.println("Título obtenido: " + tituloActual);
            System.out.println("Validación exitosa: contiene '" + textoEsperado + "'");

        } finally {
            driver.quit();
        }
    }

}
