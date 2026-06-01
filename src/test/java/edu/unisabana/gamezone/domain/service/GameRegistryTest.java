package edu.unisabana.gamezone.domain.service;

import edu.unisabana.gamezone.domain.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameRegistryTest {

    private GameRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new GameRegistry();
    }

    // Given: jugador válido, activo, edad 20, username único, región y cuenta válidas
    // When: intento registrarlo
    // Then: resultado debe ser EXITOSO
    @Test
    void shouldReturnExitosoWhenPlayerIsValid() {
        // Arrange
        Player player = new Player("gamer123", 20, true, Region.NORTE, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.EXITOSO, result);
    }

    // Given: jugador nulo
    // When: intento registrarlo
    // Then: resultado debe ser INVALIDO
    @Test
    void shouldReturnInvalidoWhenPlayerIsNull() {
        // Arrange - Act
        RegistroResultado result = registry.registrarJugador(null);
        // Assert
        assertEquals(RegistroResultado.INVALIDO, result);
    }

    // Given: jugador baneado (activo=false)
    // When: intento registrarlo
    // Then: resultado debe ser BANEADO
    @Test
    void shouldReturnBaneadoWhenPlayerIsNotActive() {
        // Arrange
        Player player = new Player("gamer456", 25, false, Region.SUR, TipoCuenta.PREMIUM);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.BANEADO, result);
    }

    // Given: jugador con username vacío
    // When: intento registrarlo
    // Then: resultado debe ser USERNAME_INVALIDO
    @Test
    void shouldReturnUsernameInvalidoWhenUsernameIsEmpty() {
        // Arrange
        Player player = new Player("", 20, true, Region.ESTE, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.USERNAME_INVALIDO, result);
    }

    // Given: jugador con username muy corto (menos de 4 caracteres)
    // When: intento registrarlo
    // Then: resultado debe ser USERNAME_INVALIDO
    @Test
    void shouldReturnUsernameInvalidoWhenUsernameTooShort() {
        // Arrange
        Player player = new Player("ab", 20, true, Region.OESTE, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.USERNAME_INVALIDO, result);
    }

    // Given: jugador con username muy largo (más de 20 caracteres)
    // When: intento registrarlo
    // Then: resultado debe ser USERNAME_INVALIDO
    @Test
    void shouldReturnUsernameInvalidoWhenUsernameTooLong() {
        // Arrange
        Player player = new Player("abcdefghijklmnopqrstu", 20, true, Region.NORTE, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.USERNAME_INVALIDO, result);
    }

    // Given: jugador con username con espacios
    // When: intento registrarlo
    // Then: resultado debe ser USERNAME_INVALIDO
    @Test
    void shouldReturnUsernameInvalidoWhenUsernameHasSpaces() {
        // Arrange
        Player player = new Player("gamer 123", 20, true, Region.SUR, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.USERNAME_INVALIDO, result);
    }

    // Given: jugador con región nula
    // When: intento registrarlo
    // Then: resultado debe ser REGION_INVALIDA
    @Test
    void shouldReturnRegionInvalidaWhenRegionIsNull() {
        // Arrange
        Player player = new Player("gamer789", 20, true, null, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.REGION_INVALIDA, result);
    }

    // Given: jugador con tipo de cuenta nulo
    // When: intento registrarlo
    // Then: resultado debe ser TIPO_INVALIDO
    @Test
    void shouldReturnTipoInvalidoWhenTipoCuentaIsNull() {
        // Arrange
        Player player = new Player("gamer999", 20, true, Region.NORTE, null);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.TIPO_INVALIDO, result);
    }

    // Given: jugador con edad 7 (menor de edad)
    // When: intento registrarlo
    // Then: resultado debe ser MENOR
    @Test
    void shouldReturnMenorWhenAgeIsUnder8() {
        // Arrange
        Player player = new Player("gamer007", 7, true, Region.NORTE, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.MENOR, result);
    }

    // Given: jugador con edad 8 (valor límite inferior)
    // When: intento registrarlo
    // Then: resultado debe ser EXITOSO
    @Test
    void shouldReturnExitosoWhenAgeIsExactly8() {
        // Arrange
        Player player = new Player("gamer008", 8, true, Region.SUR, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.EXITOSO, result);
    }

    // Given: jugador con edad 99 (valor límite superior)
    // When: intento registrarlo
    // Then: resultado debe ser EXITOSO
    @Test
    void shouldReturnExitosoWhenAgeIsExactly99() {
        // Arrange
        Player player = new Player("gamer099", 99, true, Region.ESTE, TipoCuenta.PREMIUM);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.EXITOSO, result);
    }

    // Given: jugador con edad 100 (sobre límite)
    // When: intento registrarlo
    // Then: resultado debe ser MAYOR
    @Test
    void shouldReturnMayorWhenAgeIsOver99() {
        // Arrange
        Player player = new Player("gamer100", 100, true, Region.OESTE, TipoCuenta.FREE);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.MAYOR, result);
    }

    // Given: mismo username registrado dos veces
    // When: intento registrarlo por segunda vez
    // Then: resultado debe ser DUPLICADO
    @Test
    void shouldReturnDuplicadoWhenUsernameAlreadyRegistered() {
        // Arrange
        Player player1 = new Player("gamer123", 20, true, Region.NORTE, TipoCuenta.FREE);
        Player player2 = new Player("gamer123", 25, true, Region.SUR, TipoCuenta.PREMIUM);
        registry.registrarJugador(player1);
        // Act
        RegistroResultado result = registry.registrarJugador(player2);
        // Assert
        assertEquals(RegistroResultado.DUPLICADO, result);
    }

    // Given: jugador válido con cuenta PREMIUM
    // When: intento registrarlo
    // Then: resultado debe ser EXITOSO
    @Test
    void shouldReturnExitosoWhenPlayerIsPremium() {
        // Arrange
        Player player = new Player("proGamer", 30, true, Region.OESTE, TipoCuenta.PREMIUM);
        // Act
        RegistroResultado result = registry.registrarJugador(player);
        // Assert
        assertEquals(RegistroResultado.EXITOSO, result);
    }
}