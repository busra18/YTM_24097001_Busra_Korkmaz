# Rest Assured ile API Otomatik Regresyon Testi

Yazılım Test Mühendisliği dersi proje ödevi.
**Teknolojiler:** Java 17 · Maven · JUnit 5 · Rest Assured · Hamcrest
**Test edilen servis:** [JSONPlaceholder](https://jsonplaceholder.typicode.com) (halka açık örnek REST API)

## Testler
| Sınıf | İstek | Kontroller |
|---|---|---|
| `PostsGetTest` | `GET /posts/1` | 200, body (id, userId, title), süre < 2000 ms |
| `PostsGetTest` | `GET /posts` | 200, 100 kayıt, süre |
| `PostsGetTest` | `GET /posts/9999` | 404 (negatif test) |
| `PostsCreateTest` | `POST /posts` (JSON gövde) | 201, body geri dönüşü, id üretimi, süre |

## Çalıştırma
```bash
mvn test
```
Gereksinimler: JDK 17+ ve Maven.

## Sunum
`docs/Rest_Assured_Sunum.pptx`

> Not: JSONPlaceholder sahte bir servistir; POST ile gönderilen veri gerçekten kaydedilmez, ancak doğru cevabı döner.
