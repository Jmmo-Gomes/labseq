package org.altice.labs.controller;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class LabseqRestControllerTest {

    @Test
    @DisplayName("Base cases are correct")
    void baseCases() {
        given().when().get("/labseq/0").then().statusCode(200).contentType("text/plain").body(is("0"));
        given().when().get("/labseq/1").then().statusCode(200).contentType("text/plain").body(is("1"));
        given().when().get("/labseq/2").then().statusCode(200).contentType("text/plain").body(is("0"));
        given().when().get("/labseq/3").then().statusCode(200).contentType("text/plain").body(is("1"));
    }

    @Test
    @DisplayName("Known values from the sequence")
    void knownValues() {
        given().when().get("/labseq/7").then().statusCode(200).body(equalTo("2"));
        given().when().get("/labseq/14").then().statusCode(200).body(equalTo("7"));
        given().when().get("/labseq/18").then().statusCode(200).body(equalTo("15"));
        given().when().get("/labseq/19").then().statusCode(200).body(equalTo("17"));
        given().when().get("/labseq/37").then().statusCode(200).body(equalTo("634"));
        given().when().get("/labseq/50").then().statusCode(200).body(equalTo("8505"));
    }

    @Test
    @DisplayName("Idempotent calls and cache reuse do not change results")
    void repeatedAndOutOfOrderCalls_useCacheButReturnSameValues() {
        given().when().get("/labseq/37").then().statusCode(200).body(equalTo("634"));
        given().when().get("/labseq/12").then().statusCode(200).body(equalTo("4"));
        given().when().get("/labseq/40").then().statusCode(200).body(equalTo("1155"));

        given().when().get("/labseq/37").then().statusCode(200).body(equalTo("634"));
        given().when().get("/labseq/40").then().statusCode(200).body(equalTo("1155"));
    }

    @Test
    @DisplayName("Bad input is handled")
    void badInput_returns400() {
        given().when().get("/labseq/-1").then().statusCode(400);
        given().when().get("/labseq/notANumber").then().statusCode(400);
        given().when().get("/labseq/99999999999999999999").then().statusCode(400);
    }
}