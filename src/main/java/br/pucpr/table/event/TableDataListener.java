package br.pucpr.table.event;

@FunctionalInterface
public interface TableDataListener {
  void dataChanged(TableDataEvent event);
}
