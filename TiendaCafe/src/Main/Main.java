/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Observer.Barista;
import Subject.CoffeeCooperative;
import java.util.Scanner;

/**
 *
 * @author Estudiantes
 */
public class Main {

    public static void main(String[] args) {
        CoffeeCooperative coffeeCop = new CoffeeCooperative();

        Barista b1 = new Barista("Jose", 12423);
        Barista b2 = new Barista("Andrew", 23532);

        coffeeCop.registerObserver(b1);
        coffeeCop.registerObserver(b2);

        coffeeCop.setNewMicrolot("Java", "medium-high acidity and a prolonged cocoa residual", "Colombia", 3733, "JavaCoffeeColombia", 250);
        
        coffeeCop.removeObserver(b2);
        
        coffeeCop.setNewMicrolot("Tabi", "very intense flavor, sweet at the begginig and bitter at the end", "China", 2354, "TabiTabi-Panda-Company", 500);
    }
}
