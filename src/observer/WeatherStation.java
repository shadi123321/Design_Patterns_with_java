package observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Publisher {
 private List<Subscriber> subscribers = new ArrayList<>();
 private String weather;

 @Override
 public void addSubscriber(Subscriber subscriber) {
 subscribers.add(subscriber);
 }

 @Override
 public void removeSubscriber(Subscriber subscriber) {
 subscribers.remove(subscriber);
 }

 @Override
 public void notifySubscribers() {
 for (Subscriber subscriber : subscribers) {
 subscriber.update(weather);
 }
 }

 public void setWeather(String newWeather) {
 this.weather = newWeather;
 System.out.println("\n🌤️ WeatherStation: Weather changed to → " + newWeather);
 notifySubscribers();
 }
 }