package Proxy;


    // الباب الحقيقي الذي ينفذ العمليات فعلاً
    public class WoodDoor implements Door {
        @Override
        public void open(String param) {
            System.out.println("Opening the Lab door");
        }

        @Override
        public void close() {
            System.out.println("Closing the Lab door");
        }
    }

