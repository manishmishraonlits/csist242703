package org.csist.simuduck;

public abstract class Duck {
    protected int id;
    protected int color;

    public void quack() {
        System.out.println("Quack! Quack!");
    }

    public void swim() {
        System.out.println("Hey there! look I am swimming!");
    }

    public void fly() {
        System.out.println("Hey there! look I am flying!");
    }

    abstract void display();
}