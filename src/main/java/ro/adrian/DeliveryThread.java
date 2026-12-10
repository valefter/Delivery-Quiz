package ro.adrian;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class DeliveryThread extends Thread {

    private final DeliveryGroup deliveryGroup;

    @Override
    public void run() {
        try {
            log.info("Starting delivery to {}", deliveryGroup.getLocation());

            // aici vad ca dupa ce imi printeaza number of delivery groups dupa nu mai face nimic
            // probabil asteapata prea mult cred asa ca am testat la 1 secunda si vad ca afiseaza
            //Thread.sleep(deliveryGroup.getDistance() * 1000);
            Thread.sleep(1000);

            log.info("Delivery completed to {}", deliveryGroup.getLocation());

        } catch (InterruptedException e) {
            log.error("Delivery interrupted for {}", deliveryGroup.getLocation(), e);
        }
    }
}
