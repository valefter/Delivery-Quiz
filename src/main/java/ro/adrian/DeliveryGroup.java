package ro.adrian;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
public class DeliveryGroup {

    private final String location;
    private final int distance;
    private final LocalDate deliveryDate;
    private final List<Parcel> parcels = new ArrayList<>();

    public void addParcel(Parcel parcel) {
        parcels.add(parcel);
    }

    public double getTotalValue() {
        return parcels.stream()
                .mapToDouble(Parcel::getValue)
                .sum();
    }

    public double getRevenue() {
        return distance;
    }
}
