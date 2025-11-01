package weather;

public class Main {
    public static void main(String[] args) {
        WeatherStation station = WeatherStation.getInstance();

        station.addObserver(ObserverFactory.createObserver("phone"));
        station.addObserver(ObserverFactory.createObserver("display"));

        station.setStrategy(new ManualUpdate());
        station.updateWeather();

        station.setStrategy(new ScheduledUpdate());
        station.updateWeather();
    }
}
