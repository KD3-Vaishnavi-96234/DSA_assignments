package com.dsa.undoredo;

class Operation {
    String action; // "ADD_FIRST", "ADD_LAST", "DELETE_FIRST", "DELETE_LAST"
    int value;

    public Operation(String action, int value) {
        this.action = action;
        this.value = value;
    }
}
