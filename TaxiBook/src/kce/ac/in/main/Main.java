package kce.ac.in.main;

import kce.ac.in.service.Taxiservice;

public class Main {

    public static void main(String[] args) {

        Taxiservice taxiService = new Taxiservice(4);

        taxiService.bookTaxi(1, 'A', 'B', 9);
        taxiService.bookTaxi(2, 'B', 'D', 9);
        taxiService.bookTaxi(3, 'B', 'C', 12);

        taxiService.displayDetails();
    }
}