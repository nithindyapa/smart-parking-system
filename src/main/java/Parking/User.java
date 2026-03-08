/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parking;

/**
 *
 * @author nithi
 */
public class User {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public void searchParking() {
        System.out.println(name + " is searching for parking slots...");
    }

    public void reserveSlot(String slotId) {
        System.out.println(name + " reserved slot " + slotId);
    }
}
