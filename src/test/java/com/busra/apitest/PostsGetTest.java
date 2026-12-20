package com.busra.apitest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * GET isteği testleri.
 * Her testte Rest Assured'ın given - when - then yapısı kullanılır:
 */
class PostsGetTest extends BaseTest {

    @Test
    @DisplayName("GET /posts/1 -> 200 döner ve beklenen alanlar doğrudur")
    void tekGonderiGetir_200Doner() {
        given()
                .spec(istek)                      // ortak ayarları (JSON başlıkları)
        .when()
                .get("/posts/1")                  // GET isteğini gönder
        .then()
                .statusCode(200)                  // 1) STATUS CODE kontrolü
                .body("id", equalTo(1))           // 2) BODY kontrolü: id 1 olmalı
                .body("userId", equalTo(1))       //    bu gönderi 1 numaralı kullanıcıya ait
                .body("title", not(emptyOrNullString())) // başlık boş olmamalı
                .time(lessThan(MAX_RESPONSE_TIME_MS));   // 3) SÜRE kontrolü: 2 saniyeden kısa
    }

    @Test
    @DisplayName("GET /posts -> 200 döner ve 100 gönderi listelenir")
    void gonderiListesiGetir_100KayitDoner() {
        given()
                .spec(istek)
        .when()
                .get("/posts")
        .then()
                .statusCode(200)
                .body("size()", equalTo(100))     // listede tam 100 kayıt olmalı
                .body("[0].id", equalTo(1))       // listenin ilk elemanının id'si 1
                .time(lessThan(MAX_RESPONSE_TIME_MS));
    }

    @Test
    @DisplayName("GET /posts?userId=1 -> 200 döner ve sadece 1 numaralı kullanıcının 10 gönderisi gelir")
    void kullaniciyaGoreFiltrele_10KayitDoner() {
        given()
                .spec(istek)
                .queryParam("userId", 1)          // filtre: /posts?userId=1
        .when()
                .get("/posts")
        .then()
                .statusCode(200)
                .body("size()", equalTo(10))      // bu kullanıcının 10 gönderisi var
                .body("userId", everyItem(equalTo(1))) // hepsi userId=1 olmalı
                .time(lessThan(MAX_RESPONSE_TIME_MS));
    }
}
