package ru.suntsov.classes;

public class Box<T>{
    private T object;

    public Box(){
        object = null;
    }

    public Box(T obj){
        this.object = obj;
    }

    public boolean isFull(){
        return this.object != null;
    }

    public void put(T obj){
        if(this.isFull()){
            throw new IllegalStateException("Коробка не пуста");
        }
        this.object = obj;
    }

    public T take(){
        if(this.object == null){
            throw new IllegalStateException("Коробка пуста");
        }
        T obj = this.object;
        this.object = null;
        return obj;
    }

    @Override
    public String toString(){
        if(this.isFull()) return "Коробка содержит: " + this.object;
        else return "Коробка пуста ";
    }
}