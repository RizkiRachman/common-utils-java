package com.dev.common.pagination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for {@link Pageable} class.
 *
 * @author Dev Team
 * @version 1.0
 * @since 1.0
 */
@DisplayName("Pageable Tests")
class PageableTest {

    @Test
    @DisplayName("Should create Pageable with valid parameters")
    void shouldCreatePageableWithValidParameters() {
        Pageable pageable = new Pageable(0, 10);
        assertEquals(0, pageable.getPageNumber());
        assertEquals(10, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should create Pageable with larger page number")
    void shouldCreatePageableWithLargerPageNumber() {
        Pageable pageable = new Pageable(5, 20);
        assertEquals(5, pageable.getPageNumber());
        assertEquals(20, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should throw exception when page number is negative")
    void shouldThrowExceptionWhenPageNumberIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pageable(-1, 10);
        });
    }

    @Test
    @DisplayName("Should throw exception when page size is zero")
    void shouldThrowExceptionWhenPageSizeIsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pageable(0, 0);
        });
    }

    @Test
    @DisplayName("Should throw exception when page size is negative")
    void shouldThrowExceptionWhenPageSizeIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pageable(0, -5);
        });
    }

    @Test
    @DisplayName("Should throw exception when page size exceeds maximum")
    void shouldThrowExceptionWhenPageSizeExceedsMaximum() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pageable(0, 1001);
        });
    }

    @ParameterizedTest
    @CsvSource({
            "0, 10, 0",     // First page
            "1, 10, 10",    // Second page
            "5, 20, 100",   // Sixth page with size 20
            "10, 50, 500"   // Eleventh page with size 50
    })
    @DisplayName("Should calculate offset correctly")
    void shouldCalculateOffsetCorrectly(int pageNumber, int pageSize, int expectedOffset) {
        Pageable pageable = new Pageable(pageNumber, pageSize);
        assertEquals(expectedOffset, pageable.getOffset());
    }

    @Test
    @DisplayName("Should create Pageable using ofSize factory method")
    void shouldCreatePageableUsingOfSizeFactoryMethod() {
        Pageable pageable = Pageable.ofSize(25);
        assertEquals(0, pageable.getPageNumber());
        assertEquals(25, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should create Pageable using of factory method")
    void shouldCreatePageableUsingOfFactoryMethod() {
        Pageable pageable = Pageable.of(3, 15);
        assertEquals(3, pageable.getPageNumber());
        assertEquals(15, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should create first page using first factory method")
    void shouldCreateFirstPageUsingFirstFactoryMethod() {
        Pageable pageable = Pageable.first();
        assertEquals(0, pageable.getPageNumber());
        assertEquals(Pageable.DEFAULT_PAGE_SIZE, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should create next page correctly")
    void shouldCreateNextPageCorrectly() {
        Pageable current = new Pageable(2, 10);
        Pageable next = current.next();

        assertEquals(3, next.getPageNumber());
        assertEquals(10, next.getPageSize());
    }

    @Test
    @DisplayName("Should create previous page correctly")
    void shouldCreatePreviousPageCorrectly() {
        Pageable current = new Pageable(3, 10);
        Pageable previous = current.previous();

        assertEquals(2, previous.getPageNumber());
        assertEquals(10, previous.getPageSize());
    }

    @Test
    @DisplayName("Should return same pageable when getting previous of first page")
    void shouldReturnSamePageableWhenGettingPreviousOfFirstPage() {
        Pageable first = new Pageable(0, 10);
        Pageable previous = first.previous();

        assertEquals(first.getPageNumber(), previous.getPageNumber());
        assertSame(first, previous);
    }

    @Test
    @DisplayName("Should create pageable with new size using withSize")
    void shouldCreatePageableWithNewSizeUsingWithSize() {
        Pageable original = new Pageable(5, 10);
        Pageable resized = original.withSize(20);

        assertEquals(5, resized.getPageNumber());
        assertEquals(20, resized.getPageSize());
    }

    @Test
    @DisplayName("Should throw exception when withSize receives invalid size")
    void shouldThrowExceptionWhenWithSizeReceivesInvalidSize() {
        Pageable original = new Pageable(0, 10);
        assertThrows(IllegalArgumentException.class, () -> {
            original.withSize(0);
        });
    }

    @Test
    @DisplayName("Should implement equals correctly")
    void shouldImplementEqualsCorrectly() {
        Pageable pageable1 = new Pageable(2, 10);
        Pageable pageable2 = new Pageable(2, 10);
        Pageable pageable3 = new Pageable(3, 10);
        Pageable pageable4 = new Pageable(2, 20);

        assertEquals(pageable1, pageable2);
        assertNotEquals(pageable1, pageable3);
        assertNotEquals(pageable1, pageable4);
        assertNotEquals(pageable1, null);
        assertNotEquals(pageable1, "not a pageable");
    }

    @Test
    @DisplayName("Should implement hashCode correctly")
    void shouldImplementHashCodeCorrectly() {
        Pageable pageable1 = new Pageable(2, 10);
        Pageable pageable2 = new Pageable(2, 10);

        assertEquals(pageable1.hashCode(), pageable2.hashCode());
    }

    @Test
    @DisplayName("Should provide meaningful toString")
    void shouldProvideMeaningfulToString() {
        Pageable pageable = new Pageable(2, 10);
        String str = pageable.toString();

        assertNotNull(str);
        assertTrue(str.contains("Pageable"));
        assertTrue(str.contains("pageNumber=2"));
        assertTrue(str.contains("pageSize=10"));
        assertTrue(str.contains("offset=20"));
    }

    @Test
    @DisplayName("Should verify constants")
    void shouldVerifyConstants() {
        assertEquals(20, Pageable.DEFAULT_PAGE_SIZE);
        assertEquals(1000, Pageable.MAX_PAGE_SIZE);
    }

    @Test
    @DisplayName("Should create pageable with maximum allowed size")
    void shouldCreatePageableWithMaximumAllowedSize() {
        Pageable pageable = new Pageable(0, Pageable.MAX_PAGE_SIZE);
        assertEquals(Pageable.MAX_PAGE_SIZE, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should chain pageable operations")
    void shouldChainPageableOperations() {
        Pageable first = Pageable.first();
        Pageable second = first.next();
        Pageable third = second.next();
        Pageable backToSecond = third.previous();

        assertEquals(0, first.getPageNumber());
        assertEquals(1, second.getPageNumber());
        assertEquals(2, third.getPageNumber());
        assertEquals(1, backToSecond.getPageNumber());
    }

    @Test
    @DisplayName("Should handle edge case with page number zero and minimum size")
    void shouldHandleEdgeCaseWithPageNumberZeroAndMinimumSize() {
        Pageable pageable = new Pageable(0, 1);
        assertEquals(0, pageable.getOffset());
        assertEquals(1, pageable.getPageSize());
    }

    @Test
    @DisplayName("Should create different instances for same values")
    void shouldCreateDifferentInstancesForSameValues() {
        Pageable pageable1 = new Pageable(1, 10);
        Pageable pageable2 = new Pageable(1, 10);

        assertEquals(pageable1, pageable2);
        assertNotSame(pageable1, pageable2);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10, 100, 500, 1000})
    @DisplayName("Should accept valid page sizes")
    void shouldAcceptValidPageSizes(int pageSize) {
        Pageable pageable = new Pageable(0, pageSize);
        assertEquals(pageSize, pageable.getPageSize());
    }
}