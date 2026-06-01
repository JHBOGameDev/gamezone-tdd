package edu.unisabana.gamezone.domain.service;
import edu.unisabana.gamezone.domain.model.Player;
import edu.unisabana.gamezone.domain.model.RegistroResultado;
import java.util.ArrayList;
import java.util.List;
/**
 * Servicio de registro de jugadores para GameZone.
 * Valida: nulidad, estado de ban, username, región,
 * tipo de cuenta, rango de edad y duplicados.
 */
public class GameRegistry {

    private static final int MIN_AGE = 8;
    private static final int MAX_AGE = 99;
    private static final int MIN_USERNAME_LENGTH = 4;
    private static final int MAX_USERNAME_LENGTH = 20;

    private final List<String> registeredUsernames = new ArrayList<>();

    public RegistroResultado registrarJugador(Player player) {
        if (player == null)                        return RegistroResultado.INVALIDO;
        if (!player.isActivo())                    return RegistroResultado.BANEADO;
        if (!isUsernameValido(player.getUsername())) return RegistroResultado.USERNAME_INVALIDO;
        if (player.getRegion() == null)            return RegistroResultado.REGION_INVALIDA;
        if (player.getTipoCuenta() == null)        return RegistroResultado.TIPO_INVALIDO;
        if (player.getEdad() < MIN_AGE)            return RegistroResultado.MENOR;
        if (player.getEdad() > MAX_AGE)            return RegistroResultado.MAYOR;
        if (registeredUsernames.contains(player.getUsername())) return RegistroResultado.DUPLICADO;

        registeredUsernames.add(player.getUsername());
        return RegistroResultado.EXITOSO;
    }
    /**
     * Valida que el username no sea nulo, vacío,
     * fuera de rango de longitud, o contenga espacios.
     */
    private boolean isUsernameValido(String username) {
        if (username == null || username.isEmpty())         return false;
        if (username.length() < MIN_USERNAME_LENGTH)        return false;
        if (username.length() > MAX_USERNAME_LENGTH)        return false;
        if (username.contains(" "))                         return false;
        return true;
    }
}