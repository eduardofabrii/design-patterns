package br.pucpr.table;

import br.pucpr.table.event.TableDataEvent;
import br.pucpr.table.event.TableDataListener;
import br.pucpr.table.model.TableData;

public final class StatusBar implements TableDataListener {
  private final String title;
  private final TableData data;
  private String lastChange = "nenhuma alteração";
  private boolean autoRedraw;

  public StatusBar(String title, TableData data) {
    if (data == null) {
      throw new IllegalArgumentException("Data cannot be null");
    }
    this.title = title == null ? "" : title;
    this.data = data;
    this.data.addListener(this);
  }

  public StatusBar autoRedraw() {
    this.autoRedraw = true;
    return this;
  }

  public void dispose() {
    data.removeListener(this);
  }

  @Override
  public void dataChanged(TableDataEvent event) {
    this.lastChange =
        switch (event.type()) {
          case ROW_ADDED -> "linha %d incluída".formatted(event.row() + 1);
          case ROW_REMOVED -> "linha %d removida".formatted(event.row() + 1);
          case ROW_UPDATED -> "linha %d alterada".formatted(event.row() + 1);
          case STRUCTURE_CHANGED -> "estrutura alterada";
        };
    if (autoRedraw) {
      print();
    }
  }

  public void print() {
    System.out.println(this);
  }

  @Override
  public String toString() {
    return "[%s] %d registro(s) | %s".formatted(title, data.rowCount(), lastChange);
  }
}
