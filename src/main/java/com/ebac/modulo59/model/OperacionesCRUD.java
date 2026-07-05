package com.ebac.modulo59.model;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface OperacionesCRUD<T> {
    T save(T t) throws SQLException;
    T updatedById(T t) throws SQLException;
    int deletedById(int t) throws SQLException;
    T getById(int id) throws SQLException;
}
