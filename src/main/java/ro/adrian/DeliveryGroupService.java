package ro.adrian;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DeliveryGroupService {

    public List<DeliveryGroup> groupParcels(List<Parcel> parcels) {

        Map<String, List<Parcel>> groupedParcels = parcels.stream()
                .collect(Collectors.groupingBy(
                        parcel -> parcel.getLocation() + "_" + parcel.getDeliveryDate()
                ));

        return groupedParcels.values().stream()
                .map(groupParcels -> {
                    Parcel firstParcel = groupParcels.getFirst();

                    DeliveryGroup group = new DeliveryGroup(
                            firstParcel.getLocation(),
                            firstParcel.getDistance(),
                            firstParcel.getDeliveryDate()
                    );

                    groupParcels.forEach(group::addParcel);

                    return group;
                })
                .collect(Collectors.toList());
    }
}
