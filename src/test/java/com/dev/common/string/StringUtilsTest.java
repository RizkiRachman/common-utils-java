package com.dev.common.string;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for {@link StringUtils}.
 *
 * <p>Tests cover:</p>
 * <ul>
 *   <li>ID generation (fast ID, UUID)</li>
 *   <li>String validation (empty, blank, numeric, email, phone)</li>
 *   <li>String manipulation (truncate, slug, case conversion)</li>
 *   <li>Security utilities (mask, escape HTML)</li>
 *   <li>Edge cases and null handling</li>
 * </ul>
 *
 * @author Rizki Rachman
 * @since 1.0.0
 */
@DisplayName("StringUtils Tests")
class StringUtilsTest {

    // ==================== ID Generation Tests ====================

    @Test
    @DisplayName("Should generate fast ID with default length of 16")
    void shouldGenerateFastIdWithDefaultLength() {
        String id = StringUtils.generateFastId();

        assertNotNull(id);
        assertEquals(16, id.length());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 8, 16, 32, 64, 128})
    @DisplayName("Should generate fast ID with custom length")
    void shouldGenerateFastIdWithCustomLength(int length) {
        String id = StringUtils.generateFastId(length);

        assertNotNull(id);
        assertEquals(length, id.length());
    }

    @Test
    @DisplayName("Should generate unique fast IDs")
    void shouldGenerateUniqueFastIds() {
        Set<String> ids = new HashSet<>();

        for (int i = 0; i < 1000; i++) {
            ids.add(StringUtils.generateFastId());
        }

        assertEquals(1000, ids.size(), "All IDs should be unique");
    }

    @ParameterizedTest
    @ValueSource(ints = {10, 100, 500})
    @DisplayName("Should generate fast ID with valid characters")
    void shouldGenerateFastIdWithValidCharacters(int iterations) {
        for (int i = 0; i < iterations; i++) {
            String id = StringUtils.generateFastId();
            assertTrue(id.matches("^[A-Za-z0-9]+$"),
                    "ID should contain only alphanumeric characters");
        }
    }

    @Test
    @DisplayName("Should throw exception for invalid fast ID length")
    void shouldThrowExceptionForInvalidFastIdLength() {
        assertThrows(IllegalArgumentException.class, () ->
                StringUtils.generateFastId(0));
        assertThrows(IllegalArgumentException.class, () ->
                StringUtils.generateFastId(-1));
    }

    @Test
    @DisplayName("Should generate UUID with standard format")
    void shouldGenerateUUIDWithStandardFormat() {
        String uuid = StringUtils.generateUUID();

        assertNotNull(uuid);
        assertEquals(36, uuid.length());
        assertTrue(uuid.matches(
                        "^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$"),
                "Should be valid UUID v4 format");
    }

    @Test
    @DisplayName("Should generate compact UUID without dashes")
    void shouldGenerateCompactUUIDWithoutDashes() {
        String uuid = StringUtils.generateUUIDCompact();

        assertNotNull(uuid);
        assertEquals(32, uuid.length());
        assertFalse(uuid.contains("-"));
    }

    // ==================== Empty/Blank Tests ====================

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return true for null or empty strings")
    void shouldReturnTrueForNullOrEmptyStrings(String str) {
        assertTrue(StringUtils.isEmpty(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", " ", "  ", "a", "abc"})
    @DisplayName("Should return false for non-empty strings")
    void shouldReturnFalseForNonEmptyStrings(String str) {
        assertFalse(StringUtils.isEmpty(str));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n", " \t\n "})
    @DisplayName("Should return true for null, empty, or blank strings")
    void shouldReturnTrueForBlankStrings(String str) {
        assertTrue(StringUtils.isBlank(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", " a", "a ", "a b"})
    @DisplayName("Should return false for non-blank strings")
    void shouldReturnFalseForNonBlankStrings(String str) {
        assertFalse(StringUtils.isBlank(str));
    }

    // ==================== Default Value Tests ====================

    @Test
    @DisplayName("Should return default value for blank strings")
    void shouldReturnDefaultValueForBlankStrings() {
        assertEquals("default", StringUtils.defaultIfBlank(null, "default"));
        assertEquals("default", StringUtils.defaultIfBlank("", "default"));
        assertEquals("default", StringUtils.defaultIfBlank("   ", "default"));
    }

    @Test
    @DisplayName("Should return original value for non-blank strings")
    void shouldReturnOriginalValueForNonBlankStrings() {
        assertEquals("hello", StringUtils.defaultIfBlank("hello", "default"));
        assertEquals("  hello  ", StringUtils.defaultIfBlank("  hello  ", "default"));
    }

    @Test
    @DisplayName("Should throw exception when default value is null")
    void shouldThrowExceptionWhenDefaultValueIsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                StringUtils.defaultIfBlank("test", null));
    }

    // ==================== Truncate Tests ====================

    @ParameterizedTest
    @CsvSource({
            "Hello World,8,Hello...",
            "Hello,20,Hello",
            "Short,10,Short",
            "Very Long Text Here,12,Very Long..."
    })
    @DisplayName("Should truncate strings correctly")
    void shouldTruncateStringsCorrectly(String input, int maxLength, String expected) {
        assertEquals(expected, StringUtils.truncate(input, maxLength));
    }

    @Test
    @DisplayName("Should return null when truncating null")
    void shouldReturnNullWhenTruncatingNull() {
        assertNull(StringUtils.truncate(null, 10));
    }

    @Test
    @DisplayName("Should throw exception for invalid max length")
    void shouldThrowExceptionForInvalidMaxLength() {
        assertThrows(IllegalArgumentException.class, () ->
                StringUtils.truncate("test", 3));
    }

    @Test
    @DisplayName("Should use default truncate length of 50")
    void shouldUseDefaultTruncateLength() {
        String longString = "a".repeat(100);
        String result = StringUtils.truncate(longString);

        assertEquals(50, result.length());
        assertTrue(result.endsWith("..."));
    }

    // ==================== Slug Tests ====================

    @ParameterizedTest
    @CsvSource({
            "Hello World,hello-world",
            "Java & Spring!!!,java-spring",
            "Multiple   Spaces,multiple-spaces",
            "UPPER CASE,upper-case",
            "Special!@#$%^&*()Chars,specialchars",
            " Leading Space,leading-space",
            "Trailing Space ,trailing-space"
    })
    @DisplayName("Should convert to slug format correctly")
    void shouldConvertToSlugFormatCorrectly(String input, String expected) {
        assertEquals(expected, StringUtils.toSlug(input));
    }

    @Test
    @DisplayName("Should return empty string for null slug")
    void shouldReturnEmptyStringForNullSlug() {
        assertEquals("", StringUtils.toSlug(null));
    }

    // ==================== Email Mask Tests ====================

    @ParameterizedTest
    @CsvSource({
            "john.doe@example.com,jo***@example.com",
            "ab@example.com,ab***@example.com",
            "a@example.com,a***@example.com",
            "test@domain.co.uk,te***@domain.co.uk"
    })
    @DisplayName("Should mask email correctly")
    void shouldMaskEmailCorrectly(String email, String expected) {
        assertEquals(expected, StringUtils.maskEmail(email));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"invalid-email", "no-at-sign", "@nodomain"})
    @DisplayName("Should return unchanged for invalid emails")
    void shouldReturnUnchangedForInvalidEmails(String email) {
        assertEquals(email, StringUtils.maskEmail(email));
    }

    // ==================== Phone Mask Tests ====================

    @ParameterizedTest
    @CsvSource({
            "081234567890,********7890",
            "+62 812-3456-7890,*********7890",
            "0812345678,******5678"
    })
    @DisplayName("Should mask phone correctly")
    void shouldMaskPhoneCorrectly(String phone, String expected) {
        assertEquals(expected, StringUtils.maskPhone(phone));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"123"})
    @DisplayName("Should return unchanged for invalid phones")
    void shouldReturnUnchangedForInvalidPhones(String phone) {
        assertEquals(phone, StringUtils.maskPhone(phone));
    }

    // ==================== Title Case Tests ====================

    @ParameterizedTest
    @CsvSource({
            "hello world,Hello World",
            "JAVA programming,Java Programming",
            "UPPER CASE,Upper Case",
            "single,Single"
    })
    @DisplayName("Should convert to title case correctly")
    void shouldConvertToTitleCaseCorrectly(String input, String expected) {
        assertEquals(expected, StringUtils.toTitleCase(input));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return unchanged for null or blank")
    void shouldReturnUnchangedForNullOrBlank(String input) {
        assertEquals(input, StringUtils.toTitleCase(input));
    }

    // ==================== Whitespace Tests ====================

    @Test
    @DisplayName("Should remove all whitespace")
    void shouldRemoveAllWhitespace() {
        assertEquals("HelloWorld", StringUtils.removeWhitespace("Hello World"));
        assertEquals("abc", StringUtils.removeWhitespace("a b  c"));
        assertEquals("", StringUtils.removeWhitespace("   "));
    }

    @Test
    @DisplayName("Should return null when removing whitespace from null")
    void shouldReturnNullWhenRemovingWhitespaceFromNull() {
        assertNull(StringUtils.removeWhitespace(null));
    }

    // ==================== To String Tests ====================

    @ParameterizedTest
    @CsvSource({
            "hello,hello",
            "123,123",
            "true,true"
    })
    @DisplayName("Should convert object to string")
    void shouldConvertObjectToString(Object input, String expected) {
        assertEquals(expected, StringUtils.toString(input));
    }

    @Test
    @DisplayName("Should return empty string for null")
    void shouldReturnEmptyStringForNull() {
        assertEquals("", StringUtils.toString(null));
    }

    // ==================== Numeric Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"0", "123", "9876543210"})
    @DisplayName("Should return true for numeric strings")
    void shouldReturnTrueForNumericStrings(String str) {
        assertTrue(StringUtils.isNumeric(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "12.34", "-123", "1a2", " 123 ", ""})
    @DisplayName("Should return false for non-numeric strings")
    void shouldReturnFalseForNonNumericStrings(String str) {
        assertFalse(StringUtils.isNumeric(str));
    }

    @Test
    @DisplayName("Should return false for null numeric check")
    void shouldReturnFalseForNullNumericCheck() {
        assertFalse(StringUtils.isNumeric(null));
    }

    // ==================== Email Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "user@example.com",
            "user.name@example.co.uk",
            "user+tag@example.com",
            "123@example.com"
    })
    @DisplayName("Should return true for valid emails")
    void shouldReturnTrueForValidEmails(String email) {
        assertTrue(StringUtils.isValidEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "invalid-email",
            "no-at-sign",
            "@nodomain",
            "user@",
            "user@.com",
            "user@domain.",
            "user name@example.com",
            "user@example..com"
    })
    @DisplayName("Should return false for invalid emails")
    void shouldReturnFalseForInvalidEmails(String email) {
        assertFalse(StringUtils.isValidEmail(email));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null or empty emails")
    void shouldReturnFalseForNullOrEmptyEmails(String email) {
        assertFalse(StringUtils.isValidEmail(email));
    }

    // ==================== Phone Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "081234567890",
            "+62 812-3456-7890",
            "0812-3456-7890",
            "+6281234567890"
    })
    @DisplayName("Should return true for valid phones")
    void shouldReturnTrueForValidPhones(String phone) {
        assertTrue(StringUtils.isValidPhone(phone));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "12345",
            "1234567890123456",
            "123-456",
            "abc"
    })
    @DisplayName("Should return false for invalid phones")
    void shouldReturnFalseForInvalidPhones(String phone) {
        assertFalse(StringUtils.isValidPhone(phone));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null or empty phones")
    void shouldReturnFalseForNullOrEmptyPhones(String phone) {
        assertFalse(StringUtils.isValidPhone(phone));
    }

    // ==================== Reverse Tests ====================

    @ParameterizedTest
    @CsvSource({
            "hello,olleh",
            "12345,54321",
            "a,a",
            "ab,ba"
    })
    @DisplayName("Should reverse strings correctly")
    void shouldReverseStringsCorrectly(String input, String expected) {
        assertEquals(expected, StringUtils.reverse(input));
    }

    @Test
    @DisplayName("Should return null when reversing null")
    void shouldReturnNullWhenReversingNull() {
        assertNull(StringUtils.reverse(null));
    }

    // ==================== Strip HTML Tests ====================

    @ParameterizedTest
    @CsvSource({
            "<p>Hello</p>,Hello",
            "<script>alert(1)</script>,",
            "<div><span>Text</span></div>,Text",
            "No HTML,No HTML"
    })
    @DisplayName("Should strip HTML tags correctly")
    void shouldStripHtmlTagsCorrectly(String input, String expected) {
        assertEquals(expected != null ? expected : "", StringUtils.stripHtml(input));
    }

    @Test
    @DisplayName("Should return null when stripping HTML from null")
    void shouldReturnNullWhenStrippingHtmlFromNull() {
        assertNull(StringUtils.stripHtml(null));
    }

    // ==================== Escape HTML Tests ====================

    @ParameterizedTest
    @CsvSource({
            "<script>,&lt;script&gt;",
            "Tom & Jerry,Tom &amp; Jerry",
            "\"Hello\",&quot;Hello&quot;",
            "It's,It&#x27;s"
    })
    @DisplayName("Should escape HTML correctly")
    void shouldEscapeHtmlCorrectly(String input, String expected) {
        assertEquals(expected, StringUtils.escapeHtml(input));
    }

    @Test
    @DisplayName("Should return null when escaping HTML from null")
    void shouldReturnNullWhenEscapingHtmlFromNull() {
        assertNull(StringUtils.escapeHtml(null));
    }

    // ==================== Join Tests ====================

    @ParameterizedTest
    @CsvSource({
            "a,b,c",
            "2024,03,28"
    })
    @DisplayName("Should join strings with delimiter")
    void shouldJoinStringsWithDelimiter(String part1, String part2, String part3) {
        assertEquals(part1 + "," + part2 + "," + part3,
                StringUtils.join(",", part1, part2, part3));
    }

    @Test
    @DisplayName("Should return empty for no parts")
    void shouldReturnEmptyForNoParts() {
        assertEquals("", StringUtils.join(","));
    }

    @Test
    @DisplayName("Should throw exception for null delimiter")
    void shouldThrowExceptionForNullDelimiter() {
        assertThrows(IllegalArgumentException.class, () ->
                StringUtils.join(null, "a", "b"));
    }

    // ==================== Start/End With Tests ====================

    @ParameterizedTest
    @CsvSource({
            "Hello,he,true",
            "Hello,HE,true",
            "Hello,HELLO,true",
            "Hello,world,false"
    })
    @DisplayName("Should check starts with ignore case")
    void shouldCheckStartsWithIgnoreCase(String str, String prefix, boolean expected) {
        assertEquals(expected, StringUtils.startsWithIgnoreCase(str, prefix));
    }

    @ParameterizedTest
    @CsvSource({
            "Hello,lo,true",
            "Hello,LO,true",
            "Hello,HELLO,true",
            "Hello,world,false"
    })
    @DisplayName("Should check ends with ignore case")
    void shouldCheckEndsWithIgnoreCase(String str, String suffix, boolean expected) {
        assertEquals(expected, StringUtils.endsWithIgnoreCase(str, suffix));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null start/end with checks")
    void shouldReturnFalseForNullStartEndWithChecks(String str) {
        assertFalse(StringUtils.startsWithIgnoreCase(str, "test"));
        assertFalse(StringUtils.endsWithIgnoreCase(str, "test"));
    }

    // ==================== Repeat Tests ====================

    @ParameterizedTest
    @CsvSource(value = {
            "ab,3,ababab",
            "*,5,*****",
            "x,1,x",
            "y,0,''"
    }, emptyValue = "")
    @DisplayName("Should repeat strings correctly")
    void shouldRepeatStringsCorrectly(String str, int count, String expected) {
        assertEquals(expected, StringUtils.repeat(str, count));
    }

    @Test
    @DisplayName("Should return empty string when repeating with count 0")
    void shouldReturnEmptyStringWhenRepeatingWithCountZero() {
        assertEquals("", StringUtils.repeat("test", 0));
    }

    @Test
    @DisplayName("Should return null when repeating null")
    void shouldReturnNullWhenRepeatingNull() {
        assertNull(StringUtils.repeat(null, 3));
    }

    @Test
    @DisplayName("Should throw exception for negative count")
    void shouldThrowExceptionForNegativeCount() {
        assertThrows(IllegalArgumentException.class, () ->
                StringUtils.repeat("test", -1));
    }
}
