package ro.adrian;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@Data
@RequiredArgsConstructor
public class Parcel {

    private final String location;
    private final int distance;
    private final double value;
    private final LocalDate deliveryDate;
}
