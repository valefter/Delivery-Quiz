package ro.adrian.reader;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ro.adrian.Parcel;
import ro.adrian.ParcelValidator;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class CSVReader {

    private final FileLinesReader fileLinesReader;
    private final ParcelValidator parcelValidator;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public List<Parcel> readCsv(String fileName) throws IOException {

        List<String> csvLines = fileLinesReader.readLines(fileName);
        List<Parcel> parcels = new ArrayList<>();

        if (csvLines.isEmpty()) {
            return parcels;
        }

        for (String line : csvLines) {
            Parcel parcel = null;

            try {
                parcel = parseCsvLine(line);
            } catch (IllegalArgumentException e) {
                log.warn("Skipping invalid CSV line: ", e);
            }

            if (parcel != null) {
                parcels.add(parcel);
            }
        }

        return parcels;
    }

    private Parcel parseCsvLine(String line) {

        parcelValidator.validate(line);

        String[] lineParts = line.split(",", -1);

        String location = lineParts[0];
        int distance = Integer.parseInt(lineParts[1]);
        double value = Double.parseDouble(lineParts[2]);
        LocalDate deliveryDate = LocalDate.parse(lineParts[3], FORMATTER);

        return new Parcel(location, distance, value, deliveryDate);
    }
}
