package com.myfirstapi.demo;

import java.util.ArrayList;
import java.util.List;

/** Simple in-memory data holder used to practice request handling. */
public class ProbandoData {
    private List<String> data = new ArrayList<>();

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
