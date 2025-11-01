package weather;

public class ManualUpdate implements UpdateStrategy {
    public void updateWeather(WeatherStation station) {
        station.setWeatherData("Sunny, 25°C");
    }
}
