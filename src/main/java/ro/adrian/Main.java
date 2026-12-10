package ro.adrian;

public class Main {

    public static void main(String[] args){
        try {
            DeliveryApplication.run();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
