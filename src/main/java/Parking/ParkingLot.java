/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parking;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author nithi
 */
public class ParkingLot {
    private final List<Slot> slots = new ArrayList<>();

    public ParkingLot() {
        slots.add(new Slot("S1"));
        slots.add(new Slot("S2"));
    }

    public void showAvailableSlots() {
        System.out.println("Available slots: S1, S2");
    }
}
