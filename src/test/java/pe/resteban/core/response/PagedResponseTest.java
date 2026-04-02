package pe.resteban.core.response;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PagedResponseTest {

    @Test
    void of_exactDivision_calculatesTotalPagesCorrectly() {
        PagedResponse<String> response = PagedResponse.of(List.of("a", "b"), 0, 2, 10L);

        assertEquals(5, response.getTotalPages());
        assertEquals(10L, response.getTotalElements());
        assertEquals(0, response.getPage());
        assertEquals(2, response.getSize());
    }

    @Test
    void of_remainder_roundsUpTotalPages() {
        PagedResponse<String> response = PagedResponse.of(List.of("a"), 0, 3, 7L);

        assertEquals(3, response.getTotalPages()); // ceil(7/3) = 3
    }

    @Test
    void of_singleElement_onePage() {
        PagedResponse<String> response = PagedResponse.of(List.of("x"), 0, 10, 1L);

        assertEquals(1, response.getTotalPages());
    }

    @Test
    void of_zeroSize_returnsZeroTotalPages() {
        PagedResponse<String> response = PagedResponse.of(List.of(), 0, 0, 0L);

        assertEquals(0, response.getTotalPages());
    }

    @Test
    void of_alwaysSuccessTrue() {
        PagedResponse<String> response = PagedResponse.of(List.of(), 0, 10, 0L);

        assertTrue(response.isSuccess());
    }
}
