/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author Estudiantes
 */
public interface Observer {
        void update(String coffeeType, String tastingNotes, String originPlace,float cropHeight, String producerName, float quantityAvailable);
        public String returnName();
}
