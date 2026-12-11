package ma.enset.devsecops;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SimulatedAccessRegressionTest {
    @Test
    void simulatedUserResponseMustBeForbidden() {
        MockHttpServletResponse simulatedResponse = new MockHttpServletResponse();
        simulatedResponse.setStatus(HttpStatus.OK.value());
        assertEquals(HttpStatus.FORBIDDEN.value(), simulatedResponse.getStatus(),
                "Synthetic regression for the required CI check");
    }
}
