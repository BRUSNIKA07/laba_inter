package com.craftinginterpreters.lox;

import java.util.HashMap;
import java.util.Map;

class Environment {
    final Environment enclosing;
    private final Map<String, Object> values = new HashMap<>();

    
    void define(String name, Object value) {
        values.put(name, value);
    }

    Object get(Token name) {
        if (values.containsKey(name.lexeme)) {
            return values.get(name.lexeme);
        }

        if (enclosing != null) {
            return enclosing.get(name);

        }

        else {
            throw new RuntimeError(name, "Undenfined" + name.lexeme + "'.");
        }
    }

    void assign(Token name, Object value) {
        if (values.containsKey(name.lexeme)) {
            values.put(name.lexeme, value);
            return ;
        }

        if (enclosing != null) {
            enclosing.assign(name, value);

            return ;
        }

        else {
            throw new RuntimeError(name, "Undefined variable" + name.lexeme + "'!");
        }
    }

    Environment(){
        enclosing = null;
    }

    Environment(Environment enclosing){
        this.enclosing = enclosing;
    }
}