package observer;

/**
 * واجهة Publisher تمثل الجهة التي تملك البيانات (الناشر)
 * وتسمح للمراقبين (Subscribers) بالاشتراك والتحديث عند التغيير.
 */
public interface Publisher {
    void addSubscriber(Subscriber subscriber);
    void removeSubscriber(Subscriber subscriber);
    void notifySubscribers();
}