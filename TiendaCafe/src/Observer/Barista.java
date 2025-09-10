/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author Estudiantes
 */
public class Barista implements Observer {
    
    private String name;
    private int id;

    public Barista(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    @Override
    public String returnName(){
        return name;
    }
    
    
    
    
    @Override
    public void update(String coffeeType, String tastingNotes, String originPlace, float cropHeight, String producerName, float quantityAvailable) {
        System.out.println("_____________________________________________");
        System.out.println("MICROLOT OF SPECIALTY COFFEE AVAILABLE");
        System.out.println("Coffee Type: " + coffeeType);
        System.out.println("Tasting Notes: " + tastingNotes);
        System.out.println("Origin Place: " + originPlace);
        System.out.println("Crop Height: " + cropHeight + " masl");
        System.out.println("Producer Name: " + producerName);
        System.out.println("Quantity Avaliable: " + quantityAvailable + " lbs");
        System.out.println("_____________________________________________");
    }

}
