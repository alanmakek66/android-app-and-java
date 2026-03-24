package com.example.translstaff;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class dictmodel {
    @SerializedName("id")
    private String id;

    @SerializedName("translatelist")
    private List<String> translatelist;

    // Gson 一定要有無參建構子
    public dictmodel() {}

    public String getId() {
        return id == null ? "" : id;
    }

    public List<String> getTranslatelist() {
        return translatelist == null ? new ArrayList<>() : translatelist;
    }

    @Override
    public String toString() {
        return "dictmodel{id='" + id + "', translatelist=" + translatelist + '}';
    }
}
