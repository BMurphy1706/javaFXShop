package com.example.project2.models;

public interface DAO<T> {
    void add(T t);
    void remove(T t);
}
