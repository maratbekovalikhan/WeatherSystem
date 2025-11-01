package weather;

public class PhoneApp implements WeatherObserver {
    public void update(String weatherData) {
        System.out.println("PhoneApp: " + weatherData);
    }
}
