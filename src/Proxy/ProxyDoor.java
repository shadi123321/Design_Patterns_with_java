package Proxy;


    // الكلاس الذي يمثل الـ Proxy (باب آمن مع تحقق)
    public class ProxyDoor implements Door {
//نحنا نعتمد على الواجهة لانه يهمنا الباب وليس الباب الخشب
        private Door door;

        // نمرر الباب الحقيقي من خلال الـ Constructor
        public ProxyDoor(Door door) {
            this.door = door;
        }
        @Override
        public void open(String password) {
            if (authenticate(password)) {
                door.open(password);
            } else {
                System.out.println("Big no! It ain't possible.");
            }
        }

        private boolean authenticate(String password) {
            // كلمة المرور الصحيحة
            return "$ecr@t".equals(password);
        }

        @Override
        public void close() {
            door.close();
        }
    }

