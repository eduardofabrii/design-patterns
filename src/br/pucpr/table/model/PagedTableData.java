package br.pucpr.table.model;

public class PagedTableData implements TableData {
  private final TableData source;
  private final int pageSize;
  private int page = 1;

  public PagedTableData(TableData source, int pageSize) {
    if (source == null) {
      throw new IllegalArgumentException("Source cannot be null");
    }
    if (pageSize < 1) {
      throw new IllegalArgumentException("Page size must be at least 1");
    }
    this.source = source;
    this.pageSize = pageSize;
  }

  public int pageCount() {
    return Math.max(1, (int) Math.ceil((double) source.rowCount() / pageSize));
  }

  public int pageNumber() {
    return page;
  }

  public int pageSize() {
    return pageSize;
  }

  public boolean hasNext() {
    return page < pageCount();
  }

  public boolean hasPrevious() {
    return page > 1;
  }

  public PagedTableData goToPage(int page) {
    this.page = Math.max(1, Math.min(page, pageCount()));
    return this;
  }

  public PagedTableData next() {
    return goToPage(page + 1);
  }

  public PagedTableData previous() {
    return goToPage(page - 1);
  }

  public PagedTableData first() {
    return goToPage(1);
  }

  public PagedTableData last() {
    return goToPage(pageCount());
  }

  private int offset() {
    return (page - 1) * pageSize;
  }

  @Override
  public int rowCount() {
    return Math.max(0, Math.min(pageSize, source.rowCount() - offset()));
  }

  @Override
  public int colCount() {
    return source.colCount();
  }

  @Override
  public String header(int col) {
    return source.header(col);
  }

  @Override
  public String get(int row, int col) {
    if (row < 0 || row >= rowCount()) {
      throw new IndexOutOfBoundsException("Row " + row + " out of range for current page");
    }
    return source.get(offset() + row, col);
  }
}
