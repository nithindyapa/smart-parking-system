/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parking;

/**
 *
 * @author nithi
 */
public class Slot {
    private final String slotId;
    private boolean available = true;

    public Slot(String slotId) {
        this.slotId = slotId;
    }

    public void reserve() {
        if(available) {
            available = false;
            System.out.println("Slot " + slotId + " reserved.");
        } else {
            System.out.println("Slot already booked.");
        }
    }

    public void release() {
        available = true;
        System.out.println("Slot released.");
    }
}
