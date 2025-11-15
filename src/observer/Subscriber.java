package observer;

/**
 * واجهة Observer تمثل الجهة التي تراقب التغييرات
 * وتُحدث نفسها عند استلام إشعار من الـ Subject.
 */

public interface Subscriber {
    void update(String weather);
}