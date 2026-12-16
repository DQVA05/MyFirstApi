package com.myfirstapi.demo;

import java.util.ArrayList;
import java.util.List;

/** Clase de práctica para guardar una lista de textos en memoria. */
public class ProbandoData {

    private final List<String> data = new ArrayList<>();

    public List<String> getData() {
        return List.copyOf(data);
    }

    public void add(String value) {
        data.add(value);
    }
}
