package com.busra.apitest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.RestAssured.given;

/**
 * Tüm test sınıflarının ortak ayarlarını tek yerde toplayan temel sınıf.
 * Amaç: tekrar eden kodu (URL, başlıklar, süre sınırı) her testte yazmamak.
 */
public abstract class BaseTest {

    // Test ettiğimiz halka açık örnek servis (sahte/fake REST API)
    protected static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    // Yanıt süresi sınırı (milisaniye). Ödevdeki "x süre altında cevap" kontrolü bu değerle yapılır.
    protected static final long MAX_RESPONSE_TIME_MS = 2000L;

    // Her istekte kullanılacak ortak ayarlar (istek şablonu)
    protected static RequestSpecification istek;

    @BeforeAll
    static void ortakAyarlar() {
        // Tüm testler bu adresi kullanır; testlerde sadece "/posts/1" yazarız
        RestAssured.baseURI = BASE_URL;

        // Ortak istek şablonu: JSON gönderiyoruz ve JSON bekliyoruz
        istek = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }
}
