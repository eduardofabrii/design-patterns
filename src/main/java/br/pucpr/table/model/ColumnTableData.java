package br.pucpr.table.model;

import br.pucpr.table.event.TableDataEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class ColumnTableData<T> extends AbstractTableData {
  private final List<ColumnData<? super T>> columns;
  private final List<T> data;

  public ColumnTableData(
      Collection<? extends T> data, Collection<? extends ColumnData<? super T>> columns) {
    this.columns = new ArrayList<>(columns);
    this.data = new ArrayList<>(data);
  }

  @SafeVarargs
  public ColumnTableData(Collection<? extends T> data, ColumnData<? super T>... columns) {
    this(data, Arrays.asList(columns));
  }

  @Override
  public int rowCount() {
    return data.size();
  }

  @Override
  public int colCount() {
    return columns.size();
  }

  @Override
  public String header(int col) {
    return columns.get(col).header();
  }

  @Override
  public String get(int row, int col) {
    var line = data.get(row);
    return columns.get(col).get(line);
  }

  public ColumnTableData<T> add(T line) {
    data.add(line);
    fireDataChanged(TableDataEvent.rowAdded(this, data.size() - 1));
    return this;
  }

  public ColumnTableData<T> addAll(Collection<? extends T> lines) {
    if (lines.isEmpty()) {
      return this;
    }
    data.addAll(lines);
    fireDataChanged(TableDataEvent.structureChanged(this));
    return this;
  }

  public ColumnTableData<T> set(int row, T line) {
    data.set(row, line);
    fireDataChanged(TableDataEvent.rowUpdated(this, row));
    return this;
  }

  public T remove(int row) {
    final var removed = data.remove(row);
    fireDataChanged(TableDataEvent.rowRemoved(this, row));
    return removed;
  }

  public void clear() {
    if (data.isEmpty()) {
      return;
    }
    data.clear();
    fireDataChanged(TableDataEvent.structureChanged(this));
  }

  public ColumnTableData<T> addColumn(ColumnData<? super T> column) {
    columns.add(column);
    fireDataChanged(TableDataEvent.structureChanged(this));
    return this;
  }
}
