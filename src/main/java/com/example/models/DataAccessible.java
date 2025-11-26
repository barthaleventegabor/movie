// Név: Bartha Levente Gábor
// Osztály: II-N 
// 2025.11.26
package com.example.models;

import java.util.List;

public interface DataAccessible<T> {
    public List<T> index();
    public void store(T data);
    public void update(T data, int id);
    public void destroy(int id);
}
