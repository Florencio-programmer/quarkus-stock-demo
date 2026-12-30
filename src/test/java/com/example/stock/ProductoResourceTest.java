package com.example.stock;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;


@QuarkusTest
class ProductoResourceTest {

    @Test
    void deberiaResponderListadoProductos() {
        given()
          .when().get("/api/productos")
          .then()
             .statusCode(200)
             .body(notNullValue());
    }
    @Test
    void disponiblesSoloDevuelveStockMayorACero() {
        given()
                .when().get("/api/productos/disponibles")
                .then()
                .statusCode(200)
                .body("stock", everyItem(greaterThan(0)));
    }
    @Test
    void agotadosSoloDevuelveStockCero() {
        given()
                .when().get("/api/productos/agotados")
                .then()
                .statusCode(200)
                .body("findAll { it.stock != 0 }.size()", org.hamcrest.Matchers.is(0));

    }

}
