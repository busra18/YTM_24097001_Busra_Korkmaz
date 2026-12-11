package com.busra.apitest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * GET isteği testleri.
 * Her testte Rest Assured'ın given - when - then yapısı kullanılır:
 *   given -> isteği hazırla, when -> isteği gönder, then -> cevabı doğrula
 */
class PostsGetTest extends BaseTest {

    @Test
    @DisplayName("GET /posts/1 -> 200 döner ve beklenen alanlar doğrudur")
    void tekGonderiGetir_200Doner() {
        given()
                .spec(istek)                      // ortak ayarları (JSON başlıkları) kullan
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
    @DisplayName("GET /posts/9999 -> olmayan kaynak 404 döner (negatif test)")
    void olmayanGonderi_404Doner() {
        // Negatif test: servis hatalı durumda doğru cevabı veriyor mu?
        given()
                .spec(istek)
        .when()
                .get("/posts/9999")
        .then()
                .statusCode(404);                 // kaynak yok -> 404 beklenir
    }
}
