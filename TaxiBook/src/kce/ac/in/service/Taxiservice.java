package kce.ac.in.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import kce.ac.in.bean.Booking;
import kce.ac.in.bean.Taxi;

public class Taxiservice {

    private List<Taxi> taxis = new ArrayList<>();

    public Taxiservice(int taxiCount) {
        for (int i = 1; i <= taxiCount; i++) {
            taxis.add(new Taxi(i));
        }
    }

    public void bookTaxi(int customerId, char pickup, char drop, int pickupTime) {

        List<Taxi> availableTaxis = new ArrayList<>();

        for (Taxi taxi : taxis) {

            int distanceToPickup = Math.abs(taxi.getCurrentLocation() - pickup);
            int arrivalTime = taxi.getFreeTime() + distanceToPickup;

            if (arrivalTime <= pickupTime) {
                availableTaxis.add(taxi);
            }
        }

        if (availableTaxis.isEmpty()) {
            System.out.println("Booking Rejected. No Taxi Available.");
            return;
        }

        availableTaxis.sort(Comparator
                .comparingInt((Taxi t) -> Math.abs(t.getCurrentLocation() - pickup))
                .thenComparingInt(Taxi::getTotalEarnings));

        Taxi allottedTaxi = availableTaxis.get(0);

        int distance = Math.abs(drop - pickup) * 15;

        int fare;
        if (distance <= 5)
            fare = 100;
        else
            fare = 100 + (distance - 5) * 10;

        int travelTime = Math.abs(drop - pickup);
        int dropTime = pickupTime + travelTime;

        Booking booking = new Booking(customerId, pickup, drop,
                pickupTime, dropTime, fare);

        allottedTaxi.setCurrentLocation(drop);
        allottedTaxi.setFreeTime(dropTime);
        allottedTaxi.addEarnings(fare);
        allottedTaxi.addBooking(booking);

        System.out.println("Taxi can be allotted. Taxi-"
                + allottedTaxi.getTaxiId() + " is allotted.");
    }
    public void displayDetails() {

        for (Taxi taxi : taxis) {

            System.out.println("\nTaxi-" + taxi.getTaxiId() +
                    " Total Earnings: Rs. " + taxi.getTotalEarnings());

            System.out.println("BookingID  CustomerID  From  To  PickupTime  DropTime  Amount");

            for (Booking b : taxi.getBookings()) {
                System.out.println(
                        b.getBookingId() + "          " +
                                b.getCustomerId() + "           " +
                                b.getFrom() + "     " +
                                b.getTo() + "   " +
                                b.getPickupTime() + "           " +
                                b.getDropTime() + "        " +
                                b.getAmount()
                );
            }
        }
    }
}