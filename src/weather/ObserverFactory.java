package weather;

public class ObserverFactory {
    public static WeatherObserver createObserver(String type) {
        switch (type.toLowerCase()) {
            case "phone":
                return new PhoneApp();
            case "display":
                return new DisplayBoard();
            default:
                throw new IllegalArgumentException("Unknown observer: " + type);
        }
    }
}
