package ro.adrian;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ParcelValidator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public void validate(String line) {

            String[] lineParts = line.split(",", -1);

            if (lineParts.length != 4) {
                throw new IllegalArgumentException(
                        "The line must contain 4 elements");
            }

            String location = lineParts[0].trim();
            if (location.isBlank()) {
                throw new IllegalArgumentException(
                        "Location must be provided");
            }

            String distance = lineParts[1];
            if (distance.isBlank()) {
                throw new IllegalArgumentException(
                        "Distance must be provided");
            }

            try {
                int parsedDistance = Integer.parseInt(distance);

                if (parsedDistance <= 0) {
                    throw new IllegalArgumentException(
                            "Distance must be greater than 0");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "Distance must be a valid number");
            }

            String value = lineParts[2];
            if (value.isBlank()) {
                throw new IllegalArgumentException(
                        "Package value must be provided");
            }

            try {
                double parsedValue = Double.parseDouble(value);

                if (parsedValue < 0) {
                    throw new IllegalArgumentException(
                            "Package value cannot be negative");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "Package value must be a valid number");
            }

            String deliveryDate = lineParts[3];
            if (deliveryDate.isBlank()) {
                throw new IllegalArgumentException(
                        "Delivery date must be provided");
            }

            try {
                LocalDate.parse(deliveryDate, FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException(
                        "Provide a valid delivery date (yyyy-MM-dd)");
            }
        }
    }
