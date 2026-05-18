class Light {
        void turnOn() {
            System.out.println("İşıq yandı.");
        }
    }

    class NormalLamp extends Light {
        @Override
        void turnOn() {
            System.out.println("Normal lampa yandı.");
        }
    }

    class RGB_Lamp extends Light {
        @Override
        void turnOn() {
            System.out.println("RGB lampa yandı.");
            System.out.println("Rənglər dəyişir 🌈");
        }
    }

    public class SmartHome {
        static void activateDevice(Light device) {
            device.turnOn();
        }

        public static void main(String[] args) {
            activateDevice(new NormalLamp());
            activateDevice(new RGB_Lamp());
        }
    }
