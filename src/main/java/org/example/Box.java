package org.example;


// T - typ ogolny
// E - element - element kolekcji
// K, V - Key, Value - klucz i wartosc
// R - Result - typ wyniku
// ID - identyfikator

class Box<T> {

    private final T content;

    public Box(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }
}