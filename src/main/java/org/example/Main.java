package org.example;

import decorators.Corns;
import decorators.Jalepino;
import pizza.BasePizza;
import pizza.MargharitaPizza;

public class Main {
    public static void main(String[] args) {
        // Decorator pattern - where we need so many permutation and combination,
        // and layering of classes/objects, as the name says "Decorate"
        // In Technical term - To avoid "Class Explosion"

        BasePizza pizza1 = new MargharitaPizza();
        System.out.println(pizza1.getCost());

        BasePizza pizza2 =  new Corns(new Jalepino(new MargharitaPizza()));
        System.out.println(pizza2.getCost());

    }
}