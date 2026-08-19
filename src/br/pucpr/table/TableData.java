package br.pucpr.table;

public interface TableData {
  int getColumnsQuantity();
  int getRowsQuantity();
  String getColumnName(int column);
  String getValue(int row, int column);
}
