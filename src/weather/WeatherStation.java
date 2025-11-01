package weather;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private static WeatherStation instance;
    private String weatherData;
    private List<WeatherObserver> observers = new ArrayList<>();
    private UpdateStrategy strategy;

    private WeatherStation() {}

    public static WeatherStation getInstance() {
        if (instance == null) {
            instance = new WeatherStation();
            System.out.println("WeatherStation created!");
        }
        return instance;
    }

    public void setStrategy(UpdateStrategy strategy) {
        this.strategy = strategy;
    }

    public void addObserver(WeatherObserver obs) {
        observers.add(obs);
    }

    public void setWeatherData(String data) {
        this.weatherData = data;
        notifyObservers();
    }

    private void notifyObservers() {
        for (WeatherObserver obs : observers) {
            obs.update(weatherData);
        }
    }

    public void updateWeather() {
        strategy.updateWeather(this);
    }
}
