package com.example.stock;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

// RF-02. Necesita el MySQL de docker-compose levantado, con los datos de db-demo.sql.
@QuarkusTest
class ConsultarStockPorSkuTest {

    @Test
    void deberiaConsultarStockPorSku() {
        given()
          .when().get("/api/productos/SKU-001/stock")
          .then()
             .statusCode(200)
             .body("sku", is("SKU-001"))
             .body("stock", is(15));
    }

    @Test
    void deberiaResponder404SiNoExisteElSku() {
        given()
          .when().get("/api/productos/SKU-999/stock")
          .then()
             .statusCode(404);
    }
}
