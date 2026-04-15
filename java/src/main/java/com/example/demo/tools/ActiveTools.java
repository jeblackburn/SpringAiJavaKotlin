package com.example.demo.tools;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ActiveTools {

    private final List<Object> tools;

    public ActiveTools() {
        this.tools = new ArrayList<>();
    }

    public ActiveTools(List<Object> tools) {
        this.tools = new ArrayList<>(tools);
    }

    public void addTool(Object tool) {
        tools.add(tool);
    }

    public Object[] getTools() {
        return Collections.unmodifiableList(tools).toArray();
    }
}

