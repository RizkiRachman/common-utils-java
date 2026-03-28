package com.dev.common.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for {@link ValidationUtils}.
 *
 * @author Dev Team
 * @version 1.0
 * @since 1.0
 */
@DisplayName("ValidationUtils Tests")
class ValidationUtilsTest {

    // ==================== Email Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "user@example.com",
            "user.name@example.co.uk",
            "user+tag@example.com",
            "first.last@subdomain.example.com",
            "user123@test.org"
    })
    @DisplayName("Should return true for valid emails")
    void shouldReturnTrueForValidEmails(String email) {
        assertTrue(ValidationUtils.isValidEmail(email));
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
            "user@example..com",
            "user@.example.com"
    })
    @DisplayName("Should return false for invalid emails")
    void shouldReturnFalseForInvalidEmails(String email) {
        assertFalse(ValidationUtils.isValidEmail(email));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null or empty emails")
    void shouldReturnFalseForNullOrEmptyEmails(String email) {
        assertFalse(ValidationUtils.isValidEmail(email));
    }

    // ==================== Phone Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "+1234567890",
            "+12345678901234",
            "1234567890",
            "+62 812-3456-7890",
            "081234567890"
    })
    @DisplayName("Should return true for valid phones")
    void shouldReturnTrueForValidPhones(String phone) {
        assertTrue(ValidationUtils.isValidPhone(phone));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "123",
            "12345678901234567",
            "abcdefghij",
            "+",
            "+0"
    })
    @DisplayName("Should return false for invalid phones")
    void shouldReturnFalseForInvalidPhones(String phone) {
        assertFalse(ValidationUtils.isValidPhone(phone));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null or empty phones")
    void shouldReturnFalseForNullOrEmptyPhones(String phone) {
        assertFalse(ValidationUtils.isValidPhone(phone));
    }

    // ==================== URL Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "http://example.com",
            "https://example.com",
            "https://www.example.com/path",
            "https://example.com:8080/path?query=value",
            "ftp://files.example.com"
    })
    @DisplayName("Should return true for valid URLs")
    void shouldReturnTrueForValidUrls(String url) {
        assertTrue(ValidationUtils.isValidUrl(url));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "not-a-url",
            "http://",
            "https://",
            "ftp://",
            "example.com",
            "//example.com"
    })
    @DisplayName("Should return false for invalid URLs")
    void shouldReturnFalseForInvalidUrls(String url) {
        assertFalse(ValidationUtils.isValidUrl(url));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null or empty URLs")
    void shouldReturnFalseForNullOrEmptyUrls(String url) {
        assertFalse(ValidationUtils.isValidUrl(url));
    }

    // ==================== UUID Validation Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "550e8400-e29b-41d4-a716-446655440000",
            "12345678-1234-1234-1234-123456789abc",
            "AAAAAAAA-AAAA-AAAA-AAAA-AAAAAAAAAAAA"
    })
    @DisplayName("Should return true for valid UUIDs")
    void shouldReturnTrueForValidUuids(String uuid) {
        assertTrue(ValidationUtils.isValidUuid(uuid));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "not-a-uuid",
            "550e8400e29b41d4a716446655440000",
            "550e8400-e29b-41d4-a716",
            "550e8400-e29b-41d4-a716-44665544000",
            "550e8400-e29b-41d4-a716-446655440000-extra"
    })
    @DisplayName("Should return false for invalid UUIDs")
    void shouldReturnFalseForInvalidUuids(String uuid) {
        assertFalse(ValidationUtils.isValidUuid(uuid));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return false for null or empty UUIDs")
    void shouldReturnFalseForNullOrEmptyUuids(String uuid) {
        assertFalse(ValidationUtils.isValidUuid(uuid));
    }

    // ==================== Alphanumeric Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"abc", "ABC", "123", "aB1", "HelloWorld"})
    @DisplayName("Should return true for alphanumeric strings")
    void shouldReturnTrueForAlphanumeric(String str) {
        assertTrue(ValidationUtils.isAlphanumeric(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc-123", "hello world", "abc_123", "", "!@#"})
    @DisplayName("Should return false for non-alphanumeric strings")
    void shouldReturnFalseForNonAlphanumeric(String str) {
        assertFalse(ValidationUtils.isAlphanumeric(str));
    }

    @Test
    @DisplayName("Should return false for null alphanumeric check")
    void shouldReturnFalseForNullAlphanumeric() {
        assertFalse(ValidationUtils.isAlphanumeric(null));
    }

    // ==================== Numeric Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"123", "0", "-123", "9876543210"})
    @DisplayName("Should return true for numeric strings")
    void shouldReturnTrueForNumeric(String str) {
        assertTrue(ValidationUtils.isNumeric(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "12.34", "1a2", " 123 ", "", "1.5"})
    @DisplayName("Should return false for non-numeric strings")
    void shouldReturnFalseForNonNumeric(String str) {
        assertFalse(ValidationUtils.isNumeric(str));
    }

    @Test
    @DisplayName("Should return false for null numeric check")
    void shouldReturnFalseForNullNumeric() {
        assertFalse(ValidationUtils.isNumeric(null));
    }

    // ==================== Alphabetic Tests ====================

    @ParameterizedTest
    @ValueSource(strings = {"abc", "ABC", "HelloWorld"})
    @DisplayName("Should return true for alphabetic strings")
    void shouldReturnTrueForAlphabetic(String str) {
        assertTrue(ValidationUtils.isAlphabetic(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc123", "hello world", "", "123"})
    @DisplayName("Should return false for non-alphabetic strings")
    void shouldReturnFalseForNonAlphabetic(String str) {
        assertFalse(ValidationUtils.isAlphabetic(str));
    }

    @Test
    @DisplayName("Should return false for null alphabetic check")
    void shouldReturnFalseForNullAlphabetic() {
        assertFalse(ValidationUtils.isAlphabetic(null));
    }

    // ==================== Empty/Blank Tests ====================

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Should return true for null or empty strings")
    void shouldReturnTrueForNullOrEmptyStrings(String str) {
        assertTrue(ValidationUtils.isEmpty(str));
        assertFalse(ValidationUtils.isNotEmpty(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", " ", "  "})
    @DisplayName("Should return false for non-empty strings")
    void shouldReturnFalseForNonEmptyStrings(String str) {
        assertFalse(ValidationUtils.isEmpty(str));
        assertTrue(ValidationUtils.isNotEmpty(str));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n", " \t\n "})
    @DisplayName("Should return true for null, empty, or blank strings")
    void shouldReturnTrueForBlankStrings(String str) {
        assertTrue(ValidationUtils.isBlank(str));
        assertFalse(ValidationUtils.isNotBlank(str));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", " a", "a "})
    @DisplayName("Should return false for non-blank strings")
    void shouldReturnFalseForNonBlankStrings(String str) {
        assertFalse(ValidationUtils.isBlank(str));
        assertTrue(ValidationUtils.isNotBlank(str));
    }

    // ==================== Collection Tests ====================

    @Test
    @DisplayName("Should validate collection emptiness")
    void shouldValidateCollectionEmptiness() {
        assertTrue(ValidationUtils.isEmpty((Collection<?>) null));
        assertTrue(ValidationUtils.isEmpty(Collections.emptyList()));
        assertTrue(ValidationUtils.isEmpty(new ArrayList<>()));

        assertFalse(ValidationUtils.isEmpty(Collections.singletonList("item")));
        assertTrue(ValidationUtils.isNotEmpty(Collections.singletonList("item")));
    }

    @Test
    @DisplayName("Should validate map emptiness")
    void shouldValidateMapEmptiness() {
        assertTrue(ValidationUtils.isEmpty((Map<?, ?>) null));
        assertTrue(ValidationUtils.isEmpty(Collections.emptyMap()));
        assertTrue(ValidationUtils.isEmpty(new HashMap<>()));

        Map<String, String> map = new HashMap<>();
        map.put("key", "value");
        assertFalse(ValidationUtils.isEmpty(map));
        assertTrue(ValidationUtils.isNotEmpty(map));
    }

    @Test
    @DisplayName("Should validate array emptiness")
    void shouldValidateArrayEmptiness() {
        assertTrue(ValidationUtils.isEmpty((Object[]) null));
        assertTrue(ValidationUtils.isEmpty(new Object[]{}));
        assertTrue(ValidationUtils.isEmpty(new String[]{}));

        assertFalse(ValidationUtils.isEmpty(new Object[]{"item"}));
        assertTrue(ValidationUtils.isNotEmpty(new Object[]{"item"}));
    }

    // ==================== Range Tests ====================

    @ParameterizedTest
    @CsvSource({
            "5, 0, 10, true",
            "0, 0, 10, true",
            "10, 0, 10, true",
            "-1, 0, 10, false",
            "11, 0, 10, false"
    })
    @DisplayName("Should validate int range correctly")
    void shouldValidateIntRangeCorrectly(int value, int min, int max, boolean expected) {
        assertEquals(expected, ValidationUtils.isInRange(value, min, max));
    }

    @ParameterizedTest
    @CsvSource({
            "5, 0, 10, true",
            "100, 0, 1000, true",
            "-5, -10, 0, true"
    })
    @DisplayName("Should validate long range correctly")
    void shouldValidateLongRangeCorrectly(long value, long min, long max, boolean expected) {
        assertEquals(expected, ValidationUtils.isInRange(value, min, max));
    }

    @ParameterizedTest
    @CsvSource({
            "5.5, 0.0, 10.0, true",
            "3.14, 0.0, 3.14, true",
            "-1.5, -2.0, 0.0, true"
    })
    @DisplayName("Should validate double range correctly")
    void shouldValidateDoubleRangeCorrectly(double value, double min, double max, boolean expected) {
        assertEquals(expected, ValidationUtils.isInRange(value, min, max));
    }

    // ==================== Null Tests ====================

    @Test
    @DisplayName("Should validate null correctly")
    void shouldValidateNullCorrectly() {
        assertTrue(ValidationUtils.isNull(null));
        assertFalse(ValidationUtils.isNotNull(null));

        assertFalse(ValidationUtils.isNull("not null"));
        assertTrue(ValidationUtils.isNotNull("not null"));

        assertFalse(ValidationUtils.isNull(new Object()));
        assertTrue(ValidationUtils.isNotNull(new Object()));
    }

    @Test
    @DisplayName("Should validate all not null correctly")
    void shouldValidateAllNotNullCorrectly() {
        assertTrue(ValidationUtils.allNotNull("a", "b", "c"));
        assertTrue(ValidationUtils.allNotNull(new Object(), new Object()));
        assertTrue(ValidationUtils.allNotNull("single"));

        assertFalse(ValidationUtils.allNotNull((Object[]) null));
        assertFalse(ValidationUtils.allNotNull("a", null, "c"));
        assertFalse(ValidationUtils.allNotNull(null, null));
    }

    @Test
    @DisplayName("Should validate any not null correctly")
    void shouldValidateAnyNotNullCorrectly() {
        assertTrue(ValidationUtils.anyNotNull("a", null, null));
        assertTrue(ValidationUtils.anyNotNull(null, "b", null));
        assertTrue(ValidationUtils.anyNotNull("single"));
        assertTrue(ValidationUtils.anyNotNull("a", "b", "c"));

        assertFalse(ValidationUtils.anyNotNull((Object[]) null));
        assertFalse(ValidationUtils.anyNotNull(null, null, null));
    }

    // ==================== Equality Tests ====================

    @Test
    @DisplayName("Should validate equality correctly")
    void shouldValidateEqualityCorrectly() {
        String str1 = "test";
        String str2 = "test";
        String str3 = "different";

        assertTrue(ValidationUtils.isEqual(str1, str2));
        assertTrue(ValidationUtils.isEqual(null, null));
        assertFalse(ValidationUtils.isEqual(str1, str3));
        assertFalse(ValidationUtils.isEqual(str1, null));
        assertFalse(ValidationUtils.isEqual(null, str1));

        assertTrue(ValidationUtils.isNotEqual(str1, str3));
        assertTrue(ValidationUtils.isNotEqual(str1, null));
        assertTrue(ValidationUtils.isNotEqual(null, str1));
        assertFalse(ValidationUtils.isNotEqual(str1, str2));
        assertFalse(ValidationUtils.isNotEqual(null, null));
    }

    @Test
    @DisplayName("Should handle edge cases")
    void shouldHandleEdgeCases() {
        // Empty collections/maps/arrays should be empty
        assertTrue(ValidationUtils.isEmpty(Collections.emptyList()));
        assertTrue(ValidationUtils.isEmpty(Collections.emptyMap()));
        assertTrue(ValidationUtils.isEmpty(new Object[]{}));

        // Single item should not be empty
        assertFalse(ValidationUtils.isEmpty(Collections.singletonList(1)));
        assertFalse(ValidationUtils.isEmpty(Collections.singletonMap("key", "value")));
        assertFalse(ValidationUtils.isEmpty(new Object[]{1}));

        // Range boundaries
        assertTrue(ValidationUtils.isInRange(0, 0, 0));
        assertTrue(ValidationUtils.isInRange(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertTrue(ValidationUtils.isInRange(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
}
