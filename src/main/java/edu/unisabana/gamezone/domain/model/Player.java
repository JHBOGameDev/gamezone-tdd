package edu.unisabana.gamezone.domain.model;

public class Player {
    private final String username;
    private final int edad;
    private final boolean activo;
    private final Region region;
    private final TipoCuenta tipoCuenta;

    public Player(String username, int edad, boolean activo, Region region, TipoCuenta tipoCuenta) {
        this.username = username;
        this.edad = edad;
        this.activo = activo;
        this.region = region;
        this.tipoCuenta = tipoCuenta;
    }

    public String getUsername() { return username; }
    public int getEdad() { return edad; }
    public boolean isActivo() { return activo; }
    public Region getRegion() { return region; }
    public TipoCuenta getTipoCuenta() { return tipoCuenta; }
}