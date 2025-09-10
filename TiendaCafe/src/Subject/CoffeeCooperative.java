/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subject;

import Observer.Observer;
import java.util.ArrayList;

/**
 *
 * @author Estudiantes
 */
public class CoffeeCooperative implements Subject {

    private ArrayList<Observer> observers;
    private String coffeeType;
    private String tastingNotes;
    private String originPlace;
    private float cropHeight;
    private String producerName;
    private float quantityAvailable;

    public CoffeeCooperative() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
        System.out.println("---------------------------");
        System.out.println("New Barista added: "+ o.returnName());
        System.out.println("---------------------------");
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
        System.out.println("---------------------------");
        System.out.println("Barista " + o.returnName()+ " has been removed.");
        System.out.println("---------------------------");
    }

    @Override
    public void notifyObservers() {
        int i = 1;
        for (Observer o : observers) {
            o.update(coffeeType, tastingNotes, originPlace, cropHeight, producerName, quantityAvailable);
            System.out.println("Barista "+ o.returnName() +" notified");
            i++;
        }
    }

    public void newSpecialMicrolotAvailable() {
        System.out.println("Special Microlot Available");
        notifyObservers();
    }

    public void setNewMicrolot(String coffeeType, String tastingNotes, String originPlace, float cropHeight, String producerName, float quantityAvailable) {
        this.coffeeType = coffeeType;
        this.tastingNotes = tastingNotes;
        this.originPlace = originPlace;
        this.cropHeight = cropHeight;
        this.producerName = producerName;
        this.quantityAvailable = quantityAvailable;

        newSpecialMicrolotAvailable();

    }

}
