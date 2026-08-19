package br.pucpr.planet;

import br.pucpr.table.TableData;
import java.util.ArrayList;
import java.util.List;

public class PlanetasTableData implements TableData {
  private static final String[] HEADERS = {
    String.format("%-20s", "Nome"),
    String.format("%-10s", "Diâmetro"),
    String.format("%-15s", "Dist. sol (km)"),
    String.format("%-15s", "Dist. sol (ua)"),
    String.format("%-10s", "Tipo")
  };

  private final List<Planet> planets;

  public PlanetasTableData(ArrayList<Planet> planets) {
    this.planets = new ArrayList<>();
    if (planets != null) {
      for (var planet : planets) {
        if (planet != null) {
          this.planets.add(planet);
        }
      }
    }
  }

  @Override
  public int getColumnsQuantity() {
    return HEADERS.length;
  }

  @Override
  public int getRowsQuantity() {
    return planets.size();
  }

  @Override
  public String getColumnName(int column) {
    return HEADERS[column];
  }

  @Override
  public String getValue(int row, int column) {
    var planet = planets.get(row);
    return switch (column) {
      case 0 -> String.format("%-20s", formatName(planet.name()));
      case 1 -> String.format("%,10.1f", planet.diameterKm());
      case 2 -> String.format("%,15d", planet.sunDistanceKm());
      case 3 -> String.format("%15.02f", Planet.kmToAu(planet.sunDistanceKm()));
      case 4 -> String.format("%-10s", formatType(planet.type()));
      default -> throw new IllegalArgumentException("Coluna inválida: " + column);
    };
  }

  private static String formatName(String name) {
    if (name == null || name.isEmpty()) {
      return "NÃO INFORMADO";
    }
    if (name.length() > 20) {
      name = name.substring(0, 17) + "...";
    }
    return name;
  }

  private static String formatType(PlanetType type) {
    return switch (type) {
      case ROCK -> "Rochoso";
      case GAS -> "Gasoso";
      case ICE -> "Gelado";
      case DWARF -> "Anão";
    };
  }
}
