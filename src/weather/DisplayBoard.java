package weather;

public class DisplayBoard implements WeatherObserver {
    public void update(String weatherData) {
        System.out.println("DisplayBoard: " + weatherData);
    }
}
