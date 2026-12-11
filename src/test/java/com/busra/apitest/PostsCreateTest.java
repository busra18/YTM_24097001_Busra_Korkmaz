package com.busra.apitest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * POST isteği testi (REQUEST BODY içerir).
 * Ödevdeki "en az birinde request body olmalı" şartı bu sınıfla karşılanır.
 */
class PostsCreateTest extends BaseTest {

    @Test
    @DisplayName("POST /posts -> 201 döner ve gönderilen veri cevapta aynen geri gelir")
    void yeniGonderiOlustur_201Doner() {
        // İstek gövdesi (request body): sunucuya göndereceğimiz JSON
        String istekGovdesi = """
                {
                  "title": "Rest Assured ile regresyon testi",
                  "body": "Yazılım Test Mühendisliği proje ödevi",
                  "userId": 1
                }
                """;

        given()
                .spec(istek)
                .body(istekGovdesi)               // JSON gövdeyi isteğe ekle
        .when()
                .post("/posts")                   // POST isteğini gönder
        .then()
                .statusCode(201)                  // 1) STATUS CODE: oluşturuldu -> 201
                .body("title", equalTo("Rest Assured ile regresyon testi")) // 2) BODY: gönderdiğimiz başlık geri dönmeli
                .body("body", equalTo("Yazılım Test Mühendisliği proje ödevi"))
                .body("userId", equalTo(1))
                .body("id", notNullValue())       //    sunucu yeni bir id üretmiş olmalı
                .time(lessThan(MAX_RESPONSE_TIME_MS)); // 3) SÜRE kontrolü
    }
}
