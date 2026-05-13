package com.triana.patrones.u11.post1.model;

public class Direccion {
    private final String calle;
    private final String ciudad;
    private final String codigoPostal;

    public Direccion(String calle, String ciudad, String codigoPostal) {
        if (calle == null || calle.isBlank() || ciudad == null || ciudad.isBlank() || codigoPostal == null || codigoPostal.isBlank()) {
            throw new IllegalArgumentException("Direccion invalida");
        }
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public String getCalle() { return calle; }
    public String getCiudad() { return ciudad; }
    public String getCodigoPostal() { return codigoPostal; }
}
