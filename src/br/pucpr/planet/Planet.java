package br.pucpr.planet;

public record Planet(String name, double diameterKm, long sunDistanceKm, double sunDistanceUa, PlanetType type) {

    public Planet(String name, double diameterKm, long sunDistanceKm, PlanetType type) {
        this(name, diameterKm, sunDistanceKm, sunDistanceKm / 149_597_870d, type);
    }
}
