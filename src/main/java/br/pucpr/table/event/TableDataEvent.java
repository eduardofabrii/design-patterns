package br.pucpr.table.event;

import br.pucpr.table.model.TableData;

public record TableDataEvent(TableData source, TableChangeType type, int row) {
  public TableDataEvent {
    if (source == null) {
      throw new IllegalArgumentException("Source cannot be null");
    }
    if (type == null) {
      throw new IllegalArgumentException("Type cannot be null");
    }
  }

  public boolean hasRow() {
    return row >= 0;
  }

  public static TableDataEvent rowAdded(TableData source, int row) {
    return new TableDataEvent(source, TableChangeType.ROW_ADDED, row);
  }

  public static TableDataEvent rowRemoved(TableData source, int row) {
    return new TableDataEvent(source, TableChangeType.ROW_REMOVED, row);
  }

  public static TableDataEvent rowUpdated(TableData source, int row) {
    return new TableDataEvent(source, TableChangeType.ROW_UPDATED, row);
  }

  public static TableDataEvent structureChanged(TableData source) {
    return new TableDataEvent(source, TableChangeType.STRUCTURE_CHANGED, -1);
  }
}
