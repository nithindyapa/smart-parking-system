/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parking;

/**
 *
 * @author nithi
 */
public class Reservation {
    private final int reservationId;
    private final String slotId;

    public Reservation(int reservationId, String slotId) {
        this.reservationId = reservationId;
        this.slotId = slotId;
    }

    public void confirm() {
        System.out.println("Reservation confirmed for slot " + slotId);
    }

    public void cancel() {
        System.out.println("Reservation cancelled.");
    }
}
