package org.csist.simuduck;

public class SimUDuck {
    public static void main(String[] args) {
        System.out.println("---------------------- Mallard Duck -----------------");
        Duck duck = new MallardDuck();
        // MallardDuck duck = new MallardDuck();
        duck.display();
        duck.quack();
        duck.swim();
        duck.fly();

        System.out.println("\n---------------------- Red Head Duck -----------------");
        duck = new RedheadDuck();
        duck.display();
        duck.quack();
        duck.swim();
        duck.fly();

        System.out.println("\n---------------------- Rubber Duck -----------------");
        duck = new RubberDuck();
        duck.display();
        duck.quack();
        duck.swim();
        duck.fly();
    }
}