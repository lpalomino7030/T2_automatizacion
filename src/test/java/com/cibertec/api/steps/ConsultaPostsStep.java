
package com.cibertec.api.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.restassured.response.Response;


import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ConsultaPostsStep {

    private Response respuesta;

    @Given("que tengo acceso a la API de publicaciones")
    public void accesoApi() {
        baseURI = "https://jsonplaceholder.typicode.com";
    }

    @When("realizo una solicitud GET a {string}")
    public void realizarSolicitud(String ruta) {
        respuesta = given()
                .when()
                .get(ruta);
    }

    @Then("el código de respuesta debe ser {int}")
    public void validarCodigo(int codigo) {
        respuesta.then().statusCode(codigo);
    }

    @And("la respuesta debe contener publicaciones")
    public void validarPublicaciones() {
        respuesta.then().body("size()", greaterThan(0));
    }

    @And("la publicación debe tener el identificador {int}")
    public void validarIdentificador(int id) {
        respuesta.then().body("id", equalTo(id));
    }

    @And("todas las publicaciones deben pertenecer al usuario {int}")
    public void validarUsuario(int userId) {
        respuesta.then().body("userId", everyItem(equalTo(userId)));
    }
}
