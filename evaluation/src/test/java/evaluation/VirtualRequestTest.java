
package evaluation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class VirtualRequestTest {

    @Test
    void testValidRequest() {

        VirtualRequest request = new VirtualRequest(1, 3);

        assertEquals(1, request.getOriginFloor());
        assertEquals(3, request.getDestinationFloor());
    }

    @Test
    void testSameOriginAndDestination() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new VirtualRequest(2, 2)
        );
    }

}
