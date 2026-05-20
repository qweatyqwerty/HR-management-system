package com.fukuryo.kikan.common;

import java.util.List;

public class ViewModel<T> {
    private List<T> rows;
    private Long total;

    public List<T> getRows() { return rows; }
    public void setRows(List<T> rows) { this.rows = rows; }
    public Long getTotal() { return total; }
    public void setTotal(Long total) { this.total = total; }
}
