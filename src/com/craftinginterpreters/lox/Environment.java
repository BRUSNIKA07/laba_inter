package com.craftinginterpreters.lox;

import java.util.HashMap;
import java.util.Map;

class Environment {
    private final Map<String, Object> values = new HashMap<>();

    void define(String name, Object value) {
        values.put(name, value);
    }

    Object get(Token name) {
        if (values.containsKey(name.lexeme)) {
            return values.get(name.lexeme);
        }

        else {
            throw new RuntimeError(name, "Undenfined" + name.lexeme + "'.");
        }
    }

    void assign(Token name, Object value) {
        if (value.containtsKey(name.lexeme)) {
            values.put(name.lexeme, value);
            return ;
        }

        else {
            throw new RuntimeError(name, "Undefined variable '" + name.lexeme + "'!");
        }
    }
}