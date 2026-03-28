package com.dev.common.pagination;

import java.io.Serializable;
import java.util.Objects;

/**
 * Represents pagination parameters for requesting a specific page of data.
 *
 * <p>This class encapsulates the page number and page size for pagination requests.
 * It is immutable and thread-safe.</p>
 *
 * <p><strong>Example usage:</strong></p>
 * <pre>{@code
 * // Creating pageable instances
 * Pageable firstPage = Pageable.of(0, 10); // First page, 10 items per page
 * Pageable secondPage = Pageable.of(1, 10); // Second page, 10 items per page
 * Pageable defaultPage = Pageable.ofSize(20); // Page 0 with 20 items per page
 *
 * // Using in service methods
 * public Page<User> findUsers(Pageable pageable) {
 *     int offset = pageable.getOffset();
 *     int limit = pageable.getPageSize();
 *     // Query database with offset and limit
 * }
 * }</pre>
 *
 * @author Dev Team
 * @version 1.0
 * @since 1.0
 */
public final class Pageable implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Default page size when not specified.
     */
    public static final int DEFAULT_PAGE_SIZE = 20;

    /**
     * Maximum allowed page size to prevent excessive memory usage.
     */
    public static final int MAX_PAGE_SIZE = 1000;

    /** The current page number (0-based). */
    private final int pageNumber;
    /** The number of items per page. */
    private final int pageSize;

    /**
     * Constructs a new Pageable with the given page number and page size.
     *
     * @param pageNumber the page number (0-based)
     * @param pageSize   the number of items per page
     * @throws IllegalArgumentException if pageNumber is negative
     * @throws IllegalArgumentException if pageSize is not positive or exceeds MAX_PAGE_SIZE
     */
    public Pageable(int pageNumber, int pageSize) {
        if (pageNumber < 0) {
            throw new IllegalArgumentException("Page number must not be negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("Page size must be positive");
        }
        if (pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("Page size must not exceed " + MAX_PAGE_SIZE);
        }
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
    }

    /**
     * Creates a Pageable for the first page with the given page size.
     *
     * @param pageSize the number of items per page
     * @return a Pageable instance for page 0 with the specified size
     * @throws IllegalArgumentException if pageSize is not positive or exceeds MAX_PAGE_SIZE
     */
    public static Pageable ofSize(int pageSize) {
        return new Pageable(0, pageSize);
    }

    /**
     * Creates a Pageable with the given page number and page size.
     *
     * @param pageNumber the page number (0-based)
     * @param pageSize   the number of items per page
     * @return a Pageable instance with the specified parameters
     * @throws IllegalArgumentException if pageNumber is negative
     * @throws IllegalArgumentException if pageSize is not positive or exceeds MAX_PAGE_SIZE
     */
    public static Pageable of(int pageNumber, int pageSize) {
        return new Pageable(pageNumber, pageSize);
    }

    /**
     * Creates a Pageable for the first page with default page size.
     *
     * @return a Pageable instance for page 0 with default size (20)
     */
    public static Pageable first() {
        return new Pageable(0, DEFAULT_PAGE_SIZE);
    }

    /**
     * Creates a Pageable for the next page with the same page size.
     *
     * @return a new Pageable instance with incremented page number
     */
    public Pageable next() {
        return new Pageable(pageNumber + 1, pageSize);
    }

    /**
     * Creates a Pageable for the previous page with the same page size.
     *
     * @return a new Pageable instance with decremented page number, or the first page if already at page 0
     */
    public Pageable previous() {
        return pageNumber > 0 ? new Pageable(pageNumber - 1, pageSize) : this;
    }

    /**
     * Creates a Pageable with a different page size, keeping the current page number.
     *
     * @param newPageSize the new page size
     * @return a new Pageable instance with the specified page size
     * @throws IllegalArgumentException if newPageSize is not positive or exceeds MAX_PAGE_SIZE
     */
    public Pageable withSize(int newPageSize) {
        return new Pageable(pageNumber, newPageSize);
    }

    /**
     * Returns the page number (0-based).
     *
     * @return the page number
     */
    public int getPageNumber() {
        return pageNumber;
    }

    /**
     * Returns the page size.
     *
     * @return the number of items per page
     */
    public int getPageSize() {
        return pageSize;
    }

    /**
     * Returns the offset for database queries (pageNumber * pageSize).
     *
     * @return the offset value
     */
    public int getOffset() {
        return pageNumber * pageSize;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pageable pageable = (Pageable) o;
        return pageNumber == pageable.pageNumber && pageSize == pageable.pageSize;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pageNumber, pageSize);
    }

    @Override
    public String toString() {
        return String.format("Pageable[pageNumber=%d, pageSize=%d, offset=%d]", pageNumber, pageSize, getOffset());
    }
}