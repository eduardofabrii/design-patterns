package br.pucpr.table.model;

import br.pucpr.table.event.TableDataListener;

public interface TableData {
  int rowCount();

  int colCount();

  String header(int col);

  String get(int row, int col);

  void addListener(TableDataListener listener);

  void removeListener(TableDataListener listener);
}
