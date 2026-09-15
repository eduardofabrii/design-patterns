package br.pucpr.table.model;

import br.pucpr.table.event.TableDataEvent;
import br.pucpr.table.event.TableDataListener;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractTableData implements TableData {
  private final List<TableDataListener> listeners = new ArrayList<>();

  @Override
  public final void addListener(TableDataListener listener) {
    if (listener == null) {
      throw new IllegalArgumentException("Listener cannot be null");
    }
    if (!listeners.contains(listener)) {
      listeners.add(listener);
    }
  }

  @Override
  public final void removeListener(TableDataListener listener) {
    listeners.remove(listener);
  }

  protected final void fireDataChanged(TableDataEvent event) {
    for (var listener : new ArrayList<>(listeners)) {
      listener.dataChanged(event);
    }
  }
}
