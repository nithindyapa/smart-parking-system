/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parking;

/**
 *
 * @author nithi
 */
public class Main {
    public static void main(String[] args) {

        User user = new User("Nithin");

        ParkingLot lot = new ParkingLot();
        lot.showAvailableSlots();

        user.searchParking();
        user.reserveSlot("S1");

        Reservation reservation = new Reservation(1, "S1");
        reservation.confirm();

        Payment payment = new Payment(50);
        payment.processPayment();
    }
}
