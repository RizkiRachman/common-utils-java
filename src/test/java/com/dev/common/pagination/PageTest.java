package com.dev.common.pagination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for {@link Page} class.
 *
 * @author Dev Team
 * @version 1.0
 * @since 1.0
 */
@DisplayName("Page Tests")
class PageTest {

    @Test
    @DisplayName("Should create page with valid parameters")
    void shouldCreatePageWithValidParameters() {
        List<String> content = Arrays.asList("item1", "item2", "item3");
        Page<String> page = new Page<>(content, 25, 0, 10);

        assertEquals(content, page.getContent());
        assertEquals(25, page.getTotalElements());
        assertEquals(0, page.getPageNumber());
        assertEquals(10, page.getPageSize());
    }

    @Test
    @DisplayName("Should throw exception when content is null")
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(null, 10, 0, 10);
        });
    }

    @Test
    @DisplayName("Should throw exception when total elements is negative")
    void shouldThrowExceptionWhenTotalElementsIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(Collections.emptyList(), -1, 0, 10);
        });
    }

    @Test
    @DisplayName("Should throw exception when page number is negative")
    void shouldThrowExceptionWhenPageNumberIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(Collections.emptyList(), 10, -1, 10);
        });
    }

    @Test
    @DisplayName("Should throw exception when page size is zero")
    void shouldThrowExceptionWhenPageSizeIsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(Collections.emptyList(), 10, 0, 0);
        });
    }

    @Test
    @DisplayName("Should throw exception when page size is negative")
    void shouldThrowExceptionWhenPageSizeIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(Collections.emptyList(), 10, 0, -5);
        });
    }

    @Test
    @DisplayName("Should throw exception when content size exceeds page size")
    void shouldThrowExceptionWhenContentSizeExceedsPageSize() {
        List<String> content = Arrays.asList("item1", "item2", "item3");
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(content, 3, 0, 2);
        });
    }

    @ParameterizedTest
    @CsvSource({
            "10, 0, 10, 1",   // Exactly one page
            "25, 0, 10, 3",   // Three pages
            "20, 0, 10, 2",   // Two full pages
            "21, 0, 10, 3",   // Three pages (partial last)
            "1, 0, 10, 1",    // One element
            "0, 0, 10, 0"     // Empty
    })
    @DisplayName("Should calculate total pages correctly")
    void shouldCalculateTotalPagesCorrectly(long totalElements, int pageNumber, int pageSize, int expectedPages) {
        Page<String> page = new Page<>(Collections.emptyList(), totalElements, pageNumber, pageSize);
        assertEquals(expectedPages, page.getTotalPages());
    }

    @Test
    @DisplayName("Should return correct number of elements")
    void shouldReturnCorrectNumberOfElements() {
        List<String> content = Arrays.asList("a", "b", "c");
        Page<String> page = new Page<>(content, 100, 0, 10);
        assertEquals(3, page.getNumberOfElements());
    }

    @Test
    @DisplayName("Should return number of elements equal to content size")
    void shouldReturnNumberOfElementsEqualToContentSize() {
        List<String> content = Arrays.asList("item1", "item2");
        Page<String> page = new Page<>(content, 100, 0, 10);
        assertEquals(content.size(), page.getNumberOfElements());
    }

    @Test
    @DisplayName("Should detect has next page")
    void shouldDetectHasNextPage() {
        Page<String> firstPage = new Page<>(
                Arrays.asList("item1", "item2"),
                25, 0, 10
        );
        assertTrue(firstPage.hasNext());
    }

    @Test
    @DisplayName("Should detect no next page on last page")
    void shouldDetectNoNextPageOnLastPage() {
        Page<String> lastPage = new Page<>(
                Arrays.asList("item21", "item22", "item23", "item24", "item25"),
                25, 2, 10
        );
        assertFalse(lastPage.hasNext());
    }

    @Test
    @DisplayName("Should detect has previous page")
    void shouldDetectHasPreviousPage() {
        Page<String> secondPage = new Page<>(
                Arrays.asList("item11", "item12"),
                25, 1, 10
        );
        assertTrue(secondPage.hasPrevious());
    }

    @Test
    @DisplayName("Should detect no previous page on first page")
    void shouldDetectNoPreviousPageOnFirstPage() {
        Page<String> firstPage = new Page<>(
                Arrays.asList("item1", "item2"),
                25, 0, 10
        );
        assertFalse(firstPage.hasPrevious());
    }

    @Test
    @DisplayName("Should detect first page correctly")
    void shouldDetectFirstPageCorrectly() {
        Page<String> firstPage = new Page<>(
                Arrays.asList("item1"),
                100, 0, 10
        );
        assertTrue(firstPage.isFirst());

        Page<String> secondPage = new Page<>(
                Arrays.asList("item11"),
                100, 1, 10
        );
        assertFalse(secondPage.isFirst());
    }

    @Test
    @DisplayName("Should detect last page correctly")
    void shouldDetectLastPageCorrectly() {
        Page<String> lastPage = new Page<>(
                Arrays.asList("item91", "item92", "item93", "item94", "item95"),
                95, 9, 10
        );
        assertTrue(lastPage.isLast());

        Page<String> notLastPage = new Page<>(
                Arrays.asList("item1"),
                100, 0, 10
        );
        assertFalse(notLastPage.isLast());
    }

    @Test
    @DisplayName("Should detect has content")
    void shouldDetectHasContent() {
        Page<String> pageWithContent = new Page<>(
                Arrays.asList("item1", "item2"),
                100, 0, 10
        );
        assertTrue(pageWithContent.hasContent());
    }

    @Test
    @DisplayName("Should detect no content")
    void shouldDetectNoContent() {
        Page<String> emptyPage = new Page<>(
                Collections.emptyList(),
                0, 0, 10
        );
        assertFalse(emptyPage.hasContent());
    }

    @Test
    @DisplayName("Should create next page correctly")
    void shouldCreateNextPageCorrectly() {
        Page<String> firstPage = new Page<>(
                Arrays.asList("item1", "item2"),
                25, 0, 10
        );
        List<String> nextContent = Arrays.asList("item11", "item12");
        Page<String> nextPage = firstPage.next(nextContent);

        assertEquals(1, nextPage.getPageNumber());
        assertEquals(nextContent, nextPage.getContent());
        assertEquals(firstPage.getTotalElements(), nextPage.getTotalElements());
        assertEquals(firstPage.getPageSize(), nextPage.getPageSize());
    }

    @Test
    @DisplayName("Should throw exception when creating next page from last page")
    void shouldThrowExceptionWhenCreatingNextPageFromLastPage() {
        Page<String> lastPage = new Page<>(
                Arrays.asList("item21", "item22"),
                22, 2, 10
        );
        assertThrows(IllegalStateException.class, () -> {
            lastPage.next(Arrays.asList("item31"));
        });
    }

    @Test
    @DisplayName("Should create previous page correctly")
    void shouldCreatePreviousPageCorrectly() {
        Page<String> secondPage = new Page<>(
                Arrays.asList("item11", "item12"),
                25, 1, 10
        );
        List<String> previousContent = Arrays.asList("item1", "item2");
        Page<String> previousPage = secondPage.previous(previousContent);

        assertEquals(0, previousPage.getPageNumber());
        assertEquals(previousContent, previousPage.getContent());
    }

    @Test
    @DisplayName("Should throw exception when creating previous page from first page")
    void shouldThrowExceptionWhenCreatingPreviousPageFromFirstPage() {
        Page<String> firstPage = new Page<>(
                Arrays.asList("item1"),
                10, 0, 10
        );
        assertThrows(IllegalStateException.class, () -> {
            firstPage.previous(Collections.emptyList());
        });
    }

    @Test
    @DisplayName("Should create empty page with custom size")
    void shouldCreateEmptyPageWithCustomSize() {
        Page<String> emptyPage = Page.empty(50);
        assertTrue(emptyPage.getContent().isEmpty());
        assertEquals(0, emptyPage.getTotalElements());
        assertEquals(0, emptyPage.getPageNumber());
        assertEquals(50, emptyPage.getPageSize());
    }

    @Test
    @DisplayName("Should create empty page with default size")
    void shouldCreateEmptyPageWithDefaultSize() {
        Page<String> emptyPage = Page.empty();
        assertEquals(20, emptyPage.getPageSize());
    }

    @Test
    @DisplayName("Should return unmodifiable content list")
    void shouldReturnUnmodifiableContentList() {
        List<String> content = Arrays.asList("item1", "item2");
        Page<String> page = new Page<>(content, 10, 0, 10);

        assertThrows(UnsupportedOperationException.class, () -> {
            page.getContent().add("item3");
        });
    }

    @Test
    @DisplayName("Should handle single page correctly")
    void shouldHandleSinglePageCorrectly() {
        List<String> content = Arrays.asList("item1", "item2", "item3");
        Page<String> page = new Page<>(content, 3, 0, 10);

        assertTrue(page.isFirst());
        assertTrue(page.isLast());
        assertFalse(page.hasNext());
        assertFalse(page.hasPrevious());
    }

    @Test
    @DisplayName("Should implement equals correctly")
    void shouldImplementEqualsCorrectly() {
        List<String> content1 = Arrays.asList("a", "b");
        List<String> content2 = Arrays.asList("a", "b");
        List<String> content3 = Arrays.asList("a", "c");

        Page<String> page1 = new Page<>(content1, 10, 0, 10);
        Page<String> page2 = new Page<>(content2, 10, 0, 10);
        Page<String> page3 = new Page<>(content3, 10, 0, 10);

        assertEquals(page1, page2);
        assertNotEquals(page1, page3);
    }

    @Test
    @DisplayName("Should implement hashCode correctly")
    void shouldImplementHashCodeCorrectly() {
        List<String> content = Arrays.asList("a", "b");
        Page<String> page1 = new Page<>(content, 10, 0, 10);
        Page<String> page2 = new Page<>(content, 10, 0, 10);

        assertEquals(page1.hashCode(), page2.hashCode());
    }

    @Test
    @DisplayName("Should provide meaningful toString")
    void shouldProvideMeaningfulToString() {
        List<String> content = Arrays.asList("a", "b");
        Page<String> page = new Page<>(content, 10, 0, 10);
        String str = page.toString();

        assertNotNull(str);
        assertTrue(str.contains("Page"));
        assertTrue(str.contains("totalElements=10"));
        assertTrue(str.contains("pageNumber=0"));
        assertTrue(str.contains("pageSize=10"));
    }

    @Test
    @DisplayName("Should handle edge case with total elements less than content size")
    void shouldHandleEdgeCaseWithTotalElementsLessThanContentSize() {
        // This is valid - total elements could be outdated or content has more than expected
        // Actually this should fail validation since content size > page size
        List<String> content = Arrays.asList("a", "b", "c");
        assertThrows(IllegalArgumentException.class, () -> {
            new Page<>(content, 2, 0, 2);
        });
    }

    @Test
    @DisplayName("Should handle maximum page number scenario")
    void shouldHandleMaximumPageNumberScenario() {
        // With 1000 total elements and page size 10, we have 100 pages (0-99)
        // Page 99 is the last page
        Page<String> page = new Page<>(Collections.emptyList(), 1000, 99, 10);
        assertEquals(100, page.getTotalPages());
        assertFalse(page.hasNext());
        assertTrue(page.hasPrevious());
    }

    @Test
    @DisplayName("Should handle large page size")
    void shouldHandleLargePageSize() {
        List<String> content = Collections.nCopies(1000, "item");
        Page<String> page = new Page<>(content, 1000, 0, 1000);
        assertEquals(1, page.getTotalPages());
        assertEquals(1000, page.getNumberOfElements());
    }
}