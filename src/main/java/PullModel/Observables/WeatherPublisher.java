package PullModel.Observables;

import PullModel.Observers.WeatherSubscriber;

public interface WeatherPublisher {
    public void add(WeatherSubscriber subscriber);

    public void remove(WeatherSubscriber subscriber);

    public void notifyAllObservers();

    public void setState(float temp, float humidity);

}
