package PullModel.Observers;

import PullModel.Observables.WeatherStationPull;

public class TempratureMonitor implements WeatherSubscriber{
    WeatherStationPull weatherStationPull;
    @Override
    public void update() {
        System.out.println("Update form temperature monitor:");
        System.out.println("Temperature: " + weatherStationPull.getWeatherData().getTemperature());
    }
}
