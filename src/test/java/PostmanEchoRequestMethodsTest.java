import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import study.kireeva.autotesting.EchoRequest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostmanEchoRequestMethodsTest {

    private static final String BASE_URL = "https://postman-echo.com";

    @Test
    public void testGetRequest() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get(BASE_URL + "/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", containsString("/get"))
                .extract().response();
    }

    @Test
    public void testPostWithRawTextBody() {
        String rawBody = "{\n  \"test\": \"value\"\n}";

        given()
                .baseUri(BASE_URL)
                .contentType("text/plain")
                .body(rawBody)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo("{\n  \"test\": \"value\"\n}"))
                .body("json", nullValue())
                .body("headers.content-type", containsString("text/plain"));
    }

    @Test
    public void testPostRequest() {
        EchoRequest request = new EchoRequest("bar1", "bar2");

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post(BASE_URL+"/post")
                .then()
                .statusCode(200)
                .body("json.foo1", equalTo("bar1"))
                .body("json.foo2", equalTo("bar2"));
    }

    @Test
    public void testPutRequest() {
        String body = "test echo";

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(BASE_URL + "/put")
                .then()
                .statusCode(200)
                .body("data", equalTo("test echo"))
                .body("url", containsString("/put"));
    }

    @Test
    public void testPatchRequest() {
        String body = "test echo";

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .patch(BASE_URL + "/patch")
                .then()
                .statusCode(200)
                .body("data", equalTo("test echo"))
                .body("url", containsString("/patch"));
    }

    @Test
    public void testDeleteRequest() {
        String body = "test echo";

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .delete(BASE_URL + "/delete")
                .then()
                .statusCode(200)
                .body("data", equalTo("test echo"))
                .body("url", containsString("/delete"));
    }
}
