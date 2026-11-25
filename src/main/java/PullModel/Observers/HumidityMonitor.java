package PullModel.Observers;

import PullModel.Observables.WeatherStationPull;

public class HumidityMonitor implements WeatherSubscriber{
    WeatherStationPull weatherStationPull;
    @Override
    public void update() {
        System.out.println("Update form humidity monitor:");
        System.out.println("Humidity: " + weatherStationPull.getWeatherData().getHumidity());
    }
}
