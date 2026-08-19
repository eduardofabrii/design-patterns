package br.pucpr.table;

import br.pucpr.user.Theme;

public class Table {

  private final TableData data;

  public Table(TableData data) {
    this.data = data;
  }

  public void print(boolean alignRight, Theme theme) {
    if (data == null || data.getRowsQuantity() == 0) {
      System.out.println("ERRO: Lista de usuários vazia ou nula.");
      return;
    }

    final var borderChar = theme.getBorderChar();
    final var columns = data.getColumnsQuantity();

    var headers = new String[columns];
    var widths = new int[columns];
    for (var column = 0; column < columns; column++) {
      headers[column] = data.getColumnName(column);
      widths[column] = headers[column].length();
    }

    var borderWidth = 1;
    for (var width : widths) {
      borderWidth += width + 3;
    }

    var sb = new StringBuilder();
    sb.repeat(borderChar, borderWidth).append("\n");
    sb.append(formatRow(headers, widths)).append("\n");
    sb.repeat(borderChar, borderWidth).append("\n");

    for (var row = 0; row < data.getRowsQuantity(); row++) {
      var values = new String[columns];
      for (var column = 0; column < columns; column++) {
        values[column] = data.getValue(row, column);
      }
      sb.append(formatRow(values, widths)).append("\n");
    }

    sb.repeat(borderChar, borderWidth).append("\n");

    if (alignRight) {
      var lines = sb.toString().split("\n");
      for (var line : lines) {
        System.out.println("                    " + line);
      }
    } else {
      System.out.print(sb);
    }
  }

  private String formatRow(String[] values, int[] widths) {
    var sb = new StringBuilder("|");
    for (var column = 0; column < values.length; column++) {
      sb.append(String.format(" %-" + widths[column] + "s |", values[column]));
    }
    return sb.toString();
  }
}
