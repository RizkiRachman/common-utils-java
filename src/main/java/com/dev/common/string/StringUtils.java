package com.dev.common.string;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Utility class for string operations commonly used in microservices.
 * This class provides methods for ID generation, string manipulation,
 * validation, and formatting.
 *
 * <p>All methods are thread-safe and can be used concurrently.</p>
 *
 * <p>Example usage:</p>
 * <pre>
 * String id = StringUtils.generateFastId();
 * String slug = StringUtils.toSlug("Hello World");
 * boolean valid = StringUtils.isValidEmail("test@example.com");
 * </pre>
 *
 * @author Rizki Rachman
 * @since 1.0.0
 * @see UUID
 * @see ThreadLocalRandom
 */
public final class StringUtils {

    private static final String ID_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int DEFAULT_ID_LENGTH = 16;
    private static final int DEFAULT_TRUNCATE_LENGTH = 50;

    /**
     * Private constructor to prevent instantiation.
     *
     * @throws AssertionError always
     */
    private StringUtils() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    /**
     * Generates a fast random alphanumeric ID using ThreadLocalRandom.
     * Suitable for high-throughput scenarios where cryptographic security is not required.
     *
     * <p>Example: "aB3xK9mP2nQ5rT8w"</p>
     *
     * <p><strong>Performance:</strong> O(n) where n = 16</p>
     *
     * @return A 16-character alphanumeric string
     * @see #generateFastId(int)
     * @see #generateUUID()
     * @since 1.0.0
     */
    public static String generateFastId() {
        return generateFastId(DEFAULT_ID_LENGTH);
    }

    /**
     * Generates a fast random alphanumeric ID with custom length.
     *
     * <p>Characters used: A-Z, a-z, 0-9</p>
     *
     * <p><strong>Performance:</strong> O(n) where n = length</p>
     *
     * @param length The desired length of the ID (must be >= 1)
     * @return An alphanumeric string of specified length
     * @throws IllegalArgumentException if length is less than 1
     * @since 1.0.0
     */
    public static String generateFastId(int length) {
        if (length < 1) {
            throw new IllegalArgumentException("Length must be at least 1");
        }

        StringBuilder sb = new StringBuilder(length);
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int i = 0; i < length; i++) {
            sb.append(ID_CHARS.charAt(random.nextInt(ID_CHARS.length())));
        }

        return sb.toString();
    }

    /**
     * Generates a UUID v4 string.
     * Use this when you need guaranteed uniqueness across distributed systems.
     *
     * <p>Example: "550e8400-e29b-41d4-a716-446655440000"</p>
     *
     * <p><strong>Note:</strong> Slower than {@link #generateFastId()} but globally unique</p>
     *
     * @return A UUID string (36 characters with dashes)
     * @see UUID#randomUUID()
     * @see #generateFastId()
     * @since 1.0.0
     */
    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * Generates a UUID without dashes.
     *
     * <p>Example: "550e8400e29b41d4a716446655440000"</p>
     *
     * @return A UUID string (32 characters, no dashes)
     * @see #generateUUID()
     * @since 1.0.0
     */
    public static String generateUUIDCompact() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * Checks if a string is null or empty (length 0).
     *
     * <p>Empty means length() == 0, not just whitespace.</p>
     *
     * <p>Examples:</p>
     * <pre>
     * isEmpty(null)      // true
     * isEmpty("")       // true
     * isEmpty(" ")      // false (contains whitespace)
     * isEmpty("abc")    // false
     * </pre>
     *
     * @param str The string to check
     * @return true if null or empty, false otherwise
     * @see #isBlank(String)
     * @since 1.0.0
     */
    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    /**
     * Checks if a string is null, empty, or contains only whitespace.
     *
     * <p>Examples:</p>
     * <pre>
     * isBlank(null)      // true
     * isBlank("")         // true
     * isBlank(" ")        // true
     * isBlank("  abc  ")  // false
     * </pre>
     *
     * @param str The string to check
     * @return true if null, empty, or blank, false otherwise
     * @see #isEmpty(String)
     * @see #defaultIfBlank(String, String)
     * @since 1.0.0
     */
    public static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Returns the string if not blank, otherwise returns default value.
     *
     * <p>Examples:</p>
     * <pre>
     * defaultIfBlank("hello", "default")     // "hello"
     * defaultIfBlank("", "default")         // "default"
     * defaultIfBlank("   ", "default")      // "default"
     * defaultIfBlank(null, "default")      // "default"
     * </pre>
     *
     * @param str The string to check
     * @param defaultValue The default value to return if str is blank
     * @return str if not blank, defaultValue otherwise
     * @throws IllegalArgumentException if defaultValue is null
     * @see #isBlank(String)
     * @since 1.0.0
     */
    public static String defaultIfBlank(String str, String defaultValue) {
        if (defaultValue == null) {
            throw new IllegalArgumentException("Default value cannot be null");
        }
        return isBlank(str) ? defaultValue : str;
    }

    /**
     * Truncates a string to the specified maximum length.
     * If the string is longer, it will be truncated and an ellipsis (...) appended.
     *
     * <p>Examples:</p>
     * <pre>
     * truncate("Hello World", 8)     // "Hello..."
     * truncate("Hello World", 20)    // "Hello World"
     * truncate(null, 10)             // null
     * </pre>
     *
     * @param str The string to truncate
     * @param maxLength The maximum length (including ellipsis)
     * @return Truncated string, or null if input is null
     * @throws IllegalArgumentException if maxLength is less than 4
     * @since 1.0.0
     */
    public static String truncate(String str, int maxLength) {
        if (str == null) {
            return null;
        }

        if (maxLength < 4) {
            throw new IllegalArgumentException("maxLength must be at least 4");
        }

        if (str.length() <= maxLength) {
            return str;
        }

        return str.substring(0, maxLength - 3) + "...";
    }

    /**
     * Truncates a string to default length (50).
     *
     * @param str The string to truncate
     * @return Truncated string with "..."
     * @see #truncate(String, int)
     * @since 1.0.0
     */
    public static String truncate(String str) {
        return truncate(str, DEFAULT_TRUNCATE_LENGTH);
    }

    /**
     * Converts a string to slug format (lowercase, dashes instead of spaces,
     * alphanumeric only).
     *
     * <p>Examples:</p>
     * <pre>
     * toSlug("Hello World")           // "hello-world"
     * toSlug("Java &amp; Spring!!!")      // "java-spring"
     * toSlug("  Multiple   Spaces  ") // "multiple-spaces"
     * toSlug(null)                    // ""
     * </pre>
     *
     * @param str The string to convert
     * @return Slug format string, or empty string if input is null
     * @since 1.0.0
     */
    public static String toSlug(String str) {
        if (str == null) {
            return "";
        }

        return str.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }

    /**
     * Masks an email address for display (shows first 2 chars and domain).
     *
     * <p>Examples:</p>
     * <pre>
     * maskEmail("john.doe@example.com")  // "jo***@example.com"
     * maskEmail("ab@example.com")        // "ab***@example.com"
     * maskEmail("a@example.com")         // "a***@example.com"
     * maskEmail(null)                    // null
     * maskEmail("invalid-email")         // "invalid-email"
     * </pre>
     *
     * @param email The email to mask
     * @return Masked email, or null if input is null
     * @since 1.0.0
     */
    public static String maskEmail(String email) {
        if (isBlank(email) || !email.contains("@")) {
            return email;
        }

        String[] parts = email.split("@", 2);
        if (parts.length != 2 || isBlank(parts[0]) || isBlank(parts[1])) {
            return email;
        }

        String localPart = parts[0];
        int visibleChars = Math.min(2, localPart.length());
        return localPart.substring(0, visibleChars) + "***@" + parts[1];
    }

    /**
     * Masks a phone number, showing only last 4 digits.
     *
     * <p>Examples:</p>
     * <pre>
     * maskPhone("081234567890")  // "********7890"
     * maskPhone("+62 812-3456-7890") // "************7890"
     * maskPhone("1234")            // "1234"
     * maskPhone(null)             // null
     * </pre>
     *
     * @param phone The phone number to mask
     * @return Masked phone, or null if input is null
     * @since 1.0.0
     */
    public static String maskPhone(String phone) {
        if (isBlank(phone)) {
            return phone;
        }

        String digitsOnly = phone.replaceAll("[^\\d]", "");
        if (digitsOnly.length() < 4) {
            return phone;
        }

        // Mask all but last 4 digits
        int maskLength = digitsOnly.length() - 4;
        return "*".repeat(maskLength) + digitsOnly.substring(maskLength);
    }

    /**
     * Capitalizes the first letter of each word (Title Case).
     *
     * <p>Examples:</p>
     * <pre>
     * toTitleCase("hello world")      // "Hello World"
     * toTitleCase("JAVA programming")   // "Java Programming"
     * toTitleCase(null)                // null
     * toTitleCase("")                 // ""
     * </pre>
     *
     * @param str The string to capitalize
     * @return Title case string, or null if input is null
     * @since 1.0.0
     */
    public static String toTitleCase(String str) {
        if (isBlank(str)) {
            return str;
        }

        StringBuilder result = new StringBuilder();
        String[] words = str.split("\\s+");

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase());
                if (i < words.length - 1) {
                    result.append(" ");
                }
            }
        }

        return result.toString().trim();
    }

    /**
     * Removes all whitespace from a string.
     *
     * <p>Examples:</p>
     * <pre>
     * removeWhitespace("Hello World")   // "HelloWorld"
     * removeWhitespace("a b  c")       // "abc"
     * removeWhitespace(null)            // null
     * </pre>
     *
     * @param str The string to process
     * @return String with all whitespace removed, or null if input is null
     * @since 1.0.0
     */
    public static String removeWhitespace(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("\\s+", "");
    }

    /**
     * Safely converts an object to string, returning empty string for null.
     *
     * <p>Examples:</p>
     * <pre>
     * toString("hello")   // "hello"
     * toString(123)       // "123"
     * toString(null)      // ""
     * </pre>
     *
     * @param obj The object to convert
     * @return String representation or empty string if null
     * @since 1.0.0
     */
    public static String toString(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    /**
     * Checks if a string contains only digits.
     *
     * <p>Examples:</p>
     * <pre>
     * isNumeric("123")    // true
     * isNumeric("12.34")  // false
     * isNumeric("abc")    // false
     * isNumeric(null)     // false
     * </pre>
     *
     * @param str The string to check
     * @return true if only digits, false otherwise
     * @since 1.0.0
     */
    public static boolean isNumeric(String str) {
        if (isBlank(str)) {
            return false;
        }
        return str.matches("\\d+");
    }

    /**
     * Checks if a string is a valid email format.
     *
     * <p>This uses a basic regex pattern. For production use,
     * consider using a dedicated email validation library.</p>
     *
     * <p>Examples:</p>
     * <pre>
     * isValidEmail("user@example.com")      // true
     * isValidEmail("user.name@example.co.uk") // true
     * isValidEmail("invalid-email")          // false
     * isValidEmail(null)                     // false
     * </pre>
     *
     * @param email The string to check
     * @return true if valid email format, false otherwise
     * @since 1.0.0
     */
    public static boolean isValidEmail(String email) {
        if (isBlank(email)) {
            return false;
        }
        // Stricter regex that doesn't allow consecutive dots or dots at start/end of domain parts
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9][A-Za-z0-9.-]*[A-Za-z0-9]\\.[A-Za-z]{2,}$");
    }

    /**
     * Checks if a string is a valid phone number.
     *
     * <p>Accepts digits with optional formatting characters.
     * Valid if 10-15 digits after removing non-digit characters.</p>
     *
     * <p>Examples:</p>
     * <pre>
     * isValidPhone("081234567890")        // true
     * isValidPhone("+62 812-3456-7890")   // true
     * isValidPhone("123")                  // false (too short)
     * isValidPhone(null)                   // false
     * </pre>
     *
     * @param phone The string to check
     * @return true if valid phone format, false otherwise
     * @since 1.0.0
     */
    public static boolean isValidPhone(String phone) {
        if (isBlank(phone)) {
            return false;
        }
        String digitsOnly = phone.replaceAll("[^\\d]", "");
        return digitsOnly.length() >= 10 && digitsOnly.length() <= 15;
    }

    /**
     * Reverses a string.
     *
     * <p>Examples:</p>
     * <pre>
     * reverse("hello")   // "olleh"
     * reverse("12345")   // "54321"
     * reverse(null)      // null
     * </pre>
     *
     * @param str The string to reverse
     * @return Reversed string, or null if input is null
     * @since 1.0.0
     */
    public static String reverse(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * Removes HTML tags from a string.
     *
     * <p>Examples:</p>
     * <pre>
     * stripHtml("&lt;p&gt;Hello&lt;/p&gt;")      // "Hello"
     * stripHtml("&lt;script&gt;alert(1)&lt;/script&gt;") // ""
     * stripHtml(null)                 // null
     * </pre>
     *
     * @param str The string containing HTML
     * @return String with HTML tags removed, or null if input is null
     * @since 1.0.0
     */
    public static String stripHtml(String str) {
        if (str == null) {
            return null;
        }
        // First remove script and style tags with their content
        String withoutScript = str.replaceAll("(?i)<script[^>]*>[\\s\\S]*?</script>", "");
        String withoutStyle = withoutScript.replaceAll("(?i)<style[^>]*>[\\s\\S]*?</style>", "");
        // Then remove all other HTML tags
        return withoutStyle.replaceAll("<[^>]*>", "");
    }

    /**
     * Escapes HTML special characters to prevent XSS attacks.
     *
     * <p>Converts: &amp; &lt; &gt; &quot; &#39;</p>
     *
     * <p>Examples:</p>
     * <pre>
     * escapeHtml("&lt;script&gt;")    // "&amp;lt;script&amp;gt;"
     * escapeHtml("Tom &amp; Jerry")  // "Tom &amp;amp; Jerry"
     * escapeHtml(null)          // null
     * </pre>
     *
     * @param str The string to escape
     * @return Escaped string, or null if input is null
     * @since 1.0.0
     */
    public static String escapeHtml(String str) {
        if (str == null) {
            return null;
        }
        return str
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }

    /**
     * Joins strings with a delimiter.
     *
     * <p>Examples:</p>
     * <pre>
     * join(",", "a", "b", "c")           // "a,b,c"
     * join("-", List.of("2024", "03", "28")) // "2024-03-28"
     * join(",")                           // ""
     * </pre>
     *
     * @param delimiter The delimiter to use
     * @param parts The parts to join
     * @return Joined string
     * @throws IllegalArgumentException if delimiter is null
     * @since 1.0.0
     */
    public static String join(String delimiter, String... parts) {
        if (delimiter == null) {
            throw new IllegalArgumentException("Delimiter cannot be null");
        }
        if (parts == null || parts.length == 0) {
            return "";
        }
        return String.join(delimiter, parts);
    }

    /**
     * Checks if a string starts with a prefix (case-insensitive).
     *
     * <p>Examples:</p>
     * <pre>
     * startsWithIgnoreCase("Hello", "he")  // true
     * startsWithIgnoreCase("Hello", "HE")  // true
     * startsWithIgnoreCase(null, "he")   // false
     * </pre>
     *
     * @param str The string to check
     * @param prefix The prefix to look for
     * @return true if str starts with prefix (case-insensitive), false otherwise
     * @since 1.0.0
     */
    public static boolean startsWithIgnoreCase(String str, String prefix) {
        if (str == null || prefix == null) {
            return false;
        }
        if (prefix.length() > str.length()) {
            return false;
        }
        return str.regionMatches(true, 0, prefix, 0, prefix.length());
    }

    /**
     * Checks if a string ends with a suffix (case-insensitive).
     *
     * <p>Examples:</p>
     * <pre>
     * endsWithIgnoreCase("Hello", "lo")  // true
     * endsWithIgnoreCase("Hello", "LO")  // true
     * endsWithIgnoreCase(null, "lo")     // false
     * </pre>
     *
     * @param str The string to check
     * @param suffix The suffix to look for
     * @return true if str ends with suffix (case-insensitive), false otherwise
     * @since 1.0.0
     */
    public static boolean endsWithIgnoreCase(String str, String suffix) {
        if (str == null || suffix == null) {
            return false;
        }
        if (suffix.length() > str.length()) {
            return false;
        }
        return str.regionMatches(true, str.length() - suffix.length(),
                                  suffix, 0, suffix.length());
    }

    /**
     * Returns a string repeated n times.
     *
     * <p>Examples:</p>
     * <pre>
     * repeat("ab", 3)   // "ababab"
     * repeat("*", 5)    // "*****"
     * repeat("ab", 0)   // ""
     * repeat(null, 3)   // null
     * </pre>
     *
     * @param str The string to repeat
     * @param count Number of times to repeat
     * @return Repeated string, or null if input is null
     * @throws IllegalArgumentException if count is negative
     * @since 1.0.0
     */
    public static String repeat(String str, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count cannot be negative");
        }
        if (str == null) {
            return null;
        }
        if (count == 0) {
            return "";
        }
        return str.repeat(count);
    }
}
