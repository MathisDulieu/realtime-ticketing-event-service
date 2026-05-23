package com.mathisdulieu.ticketing.event.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CorsPropertiesTest {

    @Test
    void shouldNotThrow_whenPropertiesAreComplete() {
        // Arrange
        CorsProperties corsProperties = new CorsProperties("allowedOrigin");

        // Act
        corsProperties.afterPropertiesSet();

        // Assert
        assertThat(corsProperties.allowedOrigin()).isEqualTo("allowedOrigin");
    }

    @ParameterizedTest
    @MethodSource("getCasesWithIncompleteProperties")
    void shouldThrow_whenPropertiesAreIncomplete(String allowedOrigin, String errorMessage) {
        // Arrange
        CorsProperties corsProperties = new CorsProperties(allowedOrigin);

        // Act & Assert
        assertThatThrownBy(corsProperties::afterPropertiesSet)
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(errorMessage);
    }

    private static Stream<Arguments> getCasesWithIncompleteProperties() {
        return Stream.of(
            Arguments.of(" ", "cors.allowedOrigin must be given"),
            Arguments.of(null, "cors.allowedOrigin must be given")
        );
    }

}
