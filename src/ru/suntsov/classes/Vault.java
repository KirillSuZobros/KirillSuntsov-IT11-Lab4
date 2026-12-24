package ru.suntsov.classes;

public final class Vault<T>{
    private final T object;

    public Vault(){
        object = null;
    }

    public Vault(T obj){
        this.object = obj;
    }

    public T getObject(T alt){
        if(this.object != null) return this.object;
        else return alt;
    }    

    @Override
    public String toString(){
        if(this.object != null) return "Хранилище содержит: " + this.object;
        else return "Хранилище пусто";
    }
}