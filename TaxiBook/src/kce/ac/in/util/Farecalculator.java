package kce.ac.in.util;

public class Farecalculator {

	    public static int calculateFare(char from, char to) {

	        int distance = Math.abs(to - from) * 15;

	        if (distance <= 5)
	            return 100;
	        else
	            return 100 + (distance - 5) * 10;
	    }

	    public static int calculateTravelTime(char from, char to) {
	        return Math.abs(to - from);
	    }
	}
