package com.bankkigali.loan;

import java.util.*;

public class InputValidator {

    private static Set<String> ids = new HashSet<>();

    public static String text(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String v = sc.nextLine();
            if (!v.trim().isEmpty()) return v;
            System.out.println("Empty not allowed");
        }
    }

    public static double positiveDouble(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double v = Double.parseDouble(sc.nextLine());
                if (v > 0) return v;
                System.out.println("Must be > 0");
            } catch (Exception e) {
                System.out.println("Invalid number");
            }
        }
    }

    public static int positiveInt(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int v = Integer.parseInt(sc.nextLine());
                if (v > 0) return v;
                System.out.println("Must be > 0");
            } catch (Exception e) {
                System.out.println("Invalid int");
            }
        }
    }

    public static String uniqueId(Scanner sc) {
        while (true) {
            System.out.print("Loan ID: ");
            String id = sc.nextLine();
            if (!ids.contains(id) && !id.isEmpty()) {
                ids.add(id);
                return id;
            }
            System.out.println("Duplicate/empty ID");
        }
    }
}