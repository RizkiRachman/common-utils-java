package com.dev.common.pagination;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a paginated result set with metadata about the pagination state.
 *
 * <p>This class is immutable and thread-safe. It contains the current page content,
 * total elements count, and pagination metadata like page number, page size, and
 * total pages.</p>
 *
 * <p><strong>Example usage:</strong></p>
 * <pre>{@code
 * // Creating a page with 10 items, showing page 1 of 5 (50 total items)
 * List<User> users = userService.findUsers(0, 10);
 * Page<User> page = new Page<>(users, 50, 0, 10);
 *
 * // Accessing page information
 * System.out.println("Page content: " + page.getContent());
 * System.out.println("Total elements: " + page.getTotalElements());
 * System.out.println("Current page: " + page.getPageNumber()); // 0-based
 * System.out.println("Total pages: " + page.getTotalPages());
 *
 * // Checking pagination state
 * if (page.hasNext()) {
 *     Page<User> nextPage = page.next(userService.findUsers(1, 10));
 * }
 * if (page.hasPrevious()) {
 *     System.out.println("Has previous page");
 * }
 * }</pre>
 *
 * @param <T> the type of elements in this page
 * @author Dev Team
 * @version 1.0
 * @since 1.0
 */
public final class Page<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** The content of this page. */
    private final List<T> content;
    /** The total number of elements across all pages. */
    private final long totalElements;
    /** The current page number (0-based). */
    private final int pageNumber;
    /** The size of each page. */
    private final int pageSize;

    /**
     * Constructs a new Page with the given content and pagination metadata.
     *
     * <p>The page number is 0-based (first page = 0). The total elements represent
     * the total count of elements across all pages, not just the current page.</p>
     *
     * @param content       the content of this page (must not be null)
     * @param totalElements the total number of elements across all pages
     * @param pageNumber    the current page number (0-based)
     * @param pageSize      the size of each page
     * @throws IllegalArgumentException if content is null, pageNumber is negative,
     *                                  pageSize is not positive, or totalElements is negative
     * @throws IllegalArgumentException if content size exceeds pageSize
     */
    public Page(List<T> content, long totalElements, int pageNumber, int pageSize) {
        validateArguments(content, totalElements, pageNumber, pageSize);
        this.content = Collections.unmodifiableList(content);
        this.totalElements = totalElements;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
    }

    private void validateArguments(List<T> content, long totalElements, int pageNumber, int pageSize) {
        if (content == null) {
            throw new IllegalArgumentException("Content must not be null");
        }
        if (totalElements < 0) {
            throw new IllegalArgumentException("Total elements must not be negative");
        }
        if (pageNumber < 0) {
            throw new IllegalArgumentException("Page number must not be negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("Page size must be positive");
        }
        if (content.size() > pageSize) {
            throw new IllegalArgumentException("Content size cannot exceed page size");
        }
    }

    /**
     * Returns the content of this page.
     *
     * @return an unmodifiable list of elements in this page (never null)
     */
    public List<T> getContent() {
        return content;
    }

    /**
     * Returns the total number of elements across all pages.
     *
     * @return the total elements count
     */
    public long getTotalElements() {
        return totalElements;
    }

    /**
     * Returns the current page number (0-based).
     *
     * @return the page number
     */
    public int getPageNumber() {
        return pageNumber;
    }

    /**
     * Returns the size of each page.
     *
     * @return the page size
     */
    public int getPageSize() {
        return pageSize;
    }

    /**
     * Returns the total number of pages.
     *
     * @return the total pages count, at least 1
     */
    public int getTotalPages() {
        return (int) Math.ceil((double) totalElements / pageSize);
    }

    /**
     * Returns the number of elements in this page.
     *
     * @return the number of elements currently in this page
     */
    public int getNumberOfElements() {
        return content.size();
    }

    /**
     * Returns whether this page has a next page.
     *
     * @return {@code true} if there is a next page, {@code false} otherwise
     */
    public boolean hasNext() {
        return pageNumber < getTotalPages() - 1;
    }

    /**
     * Returns whether this page has a previous page.
     *
     * @return {@code true} if there is a previous page, {@code false} otherwise
     */
    public boolean hasPrevious() {
        return pageNumber > 0;
    }

    /**
     * Returns whether this is the first page.
     *
     * @return {@code true} if this is the first page, {@code false} otherwise
     */
    public boolean isFirst() {
        return pageNumber == 0;
    }

    /**
     * Returns whether this is the last page.
     *
     * @return {@code true} if this is the last page, {@code false} otherwise
     */
    public boolean isLast() {
        return pageNumber >= getTotalPages() - 1;
    }

    /**
     * Returns whether there is any content in this page.
     *
     * @return {@code true} if the page has content, {@code false} otherwise
     */
    public boolean hasContent() {
        return !content.isEmpty();
    }

    /**
     * Creates a new page for the next page number with the given content.
     *
     * <p>This is a convenience method for creating the next page in a sequence.
     * The totalElements and pageSize remain the same.</p>
     *
     * @param nextContent the content for the next page
     * @return a new Page instance with incremented page number
     * @throws IllegalArgumentException if nextContent is null or has more elements than pageSize
     * @throws IllegalStateException if this is the last page
     */
    public Page<T> next(List<T> nextContent) {
        if (isLast()) {
            throw new IllegalStateException("Cannot get next page: this is the last page");
        }
        return new Page<>(nextContent, totalElements, pageNumber + 1, pageSize);
    }

    /**
     * Creates a new page for the previous page number with the given content.
     *
     * <p>This is a convenience method for creating the previous page in a sequence.
     * The totalElements and pageSize remain the same.</p>
     *
     * @param previousContent the content for the previous page
     * @return a new Page instance with decremented page number
     * @throws IllegalArgumentException if previousContent is null or has more elements than pageSize
     * @throws IllegalStateException if this is the first page
     */
    public Page<T> previous(List<T> previousContent) {
        if (isFirst()) {
            throw new IllegalStateException("Cannot get previous page: this is the first page");
        }
        return new Page<>(previousContent, totalElements, pageNumber - 1, pageSize);
    }

    /**
     * Returns an empty page with the specified page size.
     *
     * <p>This is a factory method for creating empty pages.</p>
     *
     * @param <T>      the type of elements
     * @param pageSize the size of each page
     * @return an empty page
     */
    public static <T> Page<T> empty(int pageSize) {
        return new Page<>(Collections.emptyList(), 0, 0, pageSize);
    }

    /**
     * Returns an empty page with default page size of 20.
     *
     * <p>This is a factory method for creating empty pages with standard size.</p>
     *
     * @param <T> the type of elements
     * @return an empty page with size 20
     */
    public static <T> Page<T> empty() {
        return empty(20);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Page<?> page = (Page<?>) o;
        return totalElements == page.totalElements &&
                pageNumber == page.pageNumber &&
                pageSize == page.pageSize &&
                Objects.equals(content, page.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, totalElements, pageNumber, pageSize);
    }

    @Override
    public String toString() {
        return String.format("Page[content=%s, totalElements=%d, pageNumber=%d, pageSize=%d, totalPages=%d]",
                content, totalElements, pageNumber, pageSize, getTotalPages());
    }
}