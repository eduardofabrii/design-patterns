package br.pucpr.planet;

import br.pucpr.user.Theme;

import java.util.ArrayList;

public class PlanetasPrinter {
  public void print(ArrayList<Planet> planets, boolean alignRight, Theme theme) {
    if (planets == null || planets.isEmpty()) {
      System.out.println("ERRO: Lista de planetas vazia ou nula.");
      return;
    }
    final var borderChar = theme.getBorderChar();

    // Borda superior e cabeçalho
    final var BORDER_WIDTH = 88;
    var sb = new StringBuilder();
    sb.repeat(borderChar, BORDER_WIDTH).append("\n");
    sb.append(String.format("| %-12s | %-12s | %-19s | %-19s | %-10s |%n", "NOME", "DIAMETRO", "DISTANCIA SOL (KM)", "DISTANCIA SOL (UA)", "TIPO"));
    sb.repeat(borderChar, BORDER_WIDTH).append("\n");
    for (var planet : planets) {
      if (planet == null) {
        continue;
      }
      sb.append(
              String.format(
                      "| %-12s | %-12s | %-19s | %-19s | %-10s | %n",
                      formatName(planet),
                      formatDiametro(planet),
                      formatSunDistance(planet),
                      formatSunDistanceUa(planet),
                      formatType(planet)));
    }
    // Borda inferior
    sb.repeat(borderChar, BORDER_WIDTH).append("\n");

    // Espaçamento
    if (alignRight) {
      var lines = sb.toString().split("\n");
      for (var line : lines) {
        System.out.println("                    " + line);
      }
    } else {
      System.out.print(sb);
    }
  }

  private static String formatName(Planet planet) {
    var name = planet.name();
    if (name == null || name.isEmpty()) {
      return "NÃO INFORMADO";
    }
    if (name.length() > 20) {
      name = name.substring(0, 17) + "...";
    }
    return name;
  }

  private static String formatDiametro(Planet planet) {
    var diameter = planet.diameterKm();
    if (diameter <= 0) {
      return "NÃO INFORMADO";
    }
    return String.format("%,.1f", diameter);
  }

  private static String formatSunDistance(Planet planet) {
    var sunDistanceKm = planet.sunDistanceKm();
    if (sunDistanceKm <= 0) {
      return "MENOR QUE 1KM";
    }
    return String.format("%,d", sunDistanceKm);
  }

  private static String formatSunDistanceUa(Planet planet) {
    var sunDistanceUa = planet.sunDistanceUa();
    if (sunDistanceUa <= 0) {
      return "MENOR QUE 1KM";
    }
    return String.format("%,d", sunDistanceUa);
  }

  private static String formatType(Planet planet) {
    var type = planet.type();

    if (type == null) {
      return "NÃO INFORMADO";
    }

    return switch (type) {
          case ROCK -> "Rochoso";
          case GAS -> "Gasoso";
          case ICE -> "Gelado";
          case DWARF -> "Anão";
    };
  }
}
