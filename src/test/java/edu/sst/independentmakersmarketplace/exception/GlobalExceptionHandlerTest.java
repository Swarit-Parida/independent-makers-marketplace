package edu.sst.independentmakersmarketplace.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.sst.independentmakersmarketplace.dto.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

class GlobalExceptionHandlerTest {

    @Test
    void catchAllReturnsSafeInternalServerErrorResponse() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/api/test");

        ResponseEntity<ErrorResponse> response =
                handler.catchAll(new IllegalStateException("secret internal detail"), request);

        assertEquals(500, response.getStatusCode().value());
        assertEquals(500, response.getBody().status());
        assertEquals("Internal server error", response.getBody().message());
        assertEquals("/api/test", response.getBody().path());
        assertTrue(response.getBody().errors().isEmpty());
    }
}
