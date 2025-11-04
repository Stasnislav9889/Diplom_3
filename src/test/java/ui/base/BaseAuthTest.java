package ui.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static api.helper.ApiHelper.deleteUser;
import static api.helper.ApiHelper.postCreateUser;
import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.apache.http.HttpStatus.SC_OK;

public class BaseAuthTest extends BaseTest {

    protected String accessToken;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        accessToken = postCreateUser(user).then()
                .statusCode(SC_OK)
                .extract().path("accessToken");
    }

    @AfterEach
    protected void tearDown() {
        deleteUser(accessToken).then()
                .log().all()
                .statusCode(SC_ACCEPTED);
        super.tearDown();
    }
}
