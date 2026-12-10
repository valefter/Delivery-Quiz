package ro.adrian;

import ro.adrian.reader.CSVReader;
import ro.adrian.reader.FileLinesReader;

import java.util.ArrayList;
import java.util.List;

public class DeliveryApplication {

    public static void run() throws Exception {

        FileLinesReader fileLinesReader = new FileLinesReader();
        ParcelValidator parcelValidator = new ParcelValidator();

        CSVReader csvReader = new CSVReader(
                fileLinesReader,
                parcelValidator
        );

        List<Parcel> parcels = csvReader.readCsv("src/main/resources/delivery.csv");

        DeliveryGroupService deliveryGroupService = new DeliveryGroupService();
        List<DeliveryGroup> groups = deliveryGroupService.groupParcels(parcels);

        System.out.println("Number of delivery groups: " + groups.size());

        List<DeliveryThread> threads = new ArrayList<>();

        for (DeliveryGroup group : groups) {
            DeliveryThread thread = new DeliveryThread(group);
            threads.add(thread);
        }

        for (DeliveryThread thread : threads) {
            thread.start();
        }

        for (DeliveryThread thread : threads) {
            thread.join();
        }

        double totalValue = groups.stream()
                .mapToDouble(DeliveryGroup::getTotalValue)
                .sum();

        double totalRevenue = groups.stream()
                .mapToDouble(DeliveryGroup::getRevenue)
                .sum();

        System.out.println("Total parcel value: " + totalValue + " LEI");
        System.out.println("Total delivery revenue: " + totalRevenue + " LEI");
    }
}
