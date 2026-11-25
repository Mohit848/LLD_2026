package PullModel.Observables;

import Data.WeatherData;
import PullModel.Observers.WeatherSubscriber;

import java.util.ArrayList;
import java.util.List;

public class WeatherStationPull implements WeatherPublisher {
    List<WeatherSubscriber> subscriberList;
    WeatherData weatherData;

    public WeatherStationPull(){
        this.subscriberList = new ArrayList<>();
        this.weatherData = new WeatherData();
    }

    @Override
    public void add(WeatherSubscriber sub) {
        subscriberList.add(sub);
    }

    @Override
    public void remove(WeatherSubscriber sub) {
        subscriberList.remove(sub);
    }

    @Override
    public void notifyAllObservers() {
        for(WeatherSubscriber sub: subscriberList){
            sub.update();
        }
    }

    @Override
    public void setState(float temp, float humidty) {
        this.weatherData = new WeatherData();
        this.weatherData.setTemperature(temp);
        this.weatherData.setHumidity(humidty);
        this.notifyAllObservers();
    }

    public WeatherData getWeatherData(){
        return weatherData;
    }
}
