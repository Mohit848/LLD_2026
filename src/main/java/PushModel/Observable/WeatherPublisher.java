package PushModel.Observable;

import PushModel.Observers.WeatherSubscriber;

public interface WeatherPublisher {
    public void add(WeatherSubscriber sub);

    public void remove(WeatherSubscriber sub);

    public void notifyAllObservers();

    public void setState(float temp, float humidty);
}
