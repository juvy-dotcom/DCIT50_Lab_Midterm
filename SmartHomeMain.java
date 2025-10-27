
public class SmartHomeMain{
    public static void main(String[] args) {
        
        System.out.println("=====DEVICES=====");
        LightBulb l1 = new LightBulb(" Google Light", " On", " Living Room", 100, " Beige");
        
        Thermostat t1 = new Thermostat(" Google Nest", " On", " Dining Room",30.0," Heating");
        Thermostat t2 = new Thermostat(" LG", "Off", " Master Bedroom", 25, " Cooling");

        Device[] devices = {l1, t1, t2};

        for (Device device : devices) {
            device.displayInfo();
            System.out.println();
        }
    }
}

class Device {

    String deviceName;
    String status;
    String location;

    static int deviceCount = 0;

    Device(){
        this.deviceName = "";
        this.status = "OFF";
        this.location = "";
        deviceCount++;
    }
    Device(String deviceName, String status, String location){
        this.deviceName = deviceName;
        this.status = status;
        this.location = location;
        deviceCount++;
    }

    void turnOn(){
        this.status = "ON";
        System.out.println(deviceName + " has Turned On");
    }

    void turnOff(){
        this.status = "OFF";
        System.out.println(deviceName + " has Turned Off");
    }

    void displayInfo(){
        System.out.println("Name: " + deviceName);
        System.out.println("Status: " + status);
        System.out.println("Location: " + location);
    }

    static void showDeviceCount(){
        System.out.println("Total Device Count: " + deviceCount);
       
    }
}

class LightBulb extends Device {
    int brightnessLevel;
    String color;

    LightBulb(String deviceName, String status, String location, int brightnessLevel, String color){
        super(deviceName, status, location);
        this.brightnessLevel = brightnessLevel;
        this.color = color;
    }
    LightBulb(String deviceName, String location){
        super(deviceName, "ON", location);
        color = "Warm White";
        brightnessLevel = 50;
    }    

    @Override 
        void displayInfo(){
            System.out.println("Name: " + deviceName);
            System.out.println("Status: " + status);
            System.out.println("Location: " + location);
            System.out.println("Brightness: " + brightnessLevel);
            System.out.println("Color: " + color);
        }
    
    void adjustBrightness(int brightnessLevel){
        if(brightnessLevel >= 0 && brightnessLevel <= 100){
        this.brightnessLevel = brightnessLevel;
        System.out.println("Adjust Brightness Level to : " + brightnessLevel);
        }
        else {
            System.out.println("Error: Brightness must be between 0-100");
        }
    }

}
class Thermostat extends Device {
    double temperature;
    String mode;

    Thermostat(String deviceName, String status, String location, double temperature, String mode){
        super(deviceName, status, location);
        this.temperature = temperature;
        this.mode = mode;
    }

    @Override
        void displayInfo(){
            System.out.println("Name: " + deviceName);
            System.out.println("Status: " + status);
            System.out.println("Location: " + location);
            System.out.println("Temperature: " + temperature);
            System.out.println("Mode: " + mode);
        }

        void setTemperature(double temperature){
            this.temperature = temperature;
            System.out.println("Set Temperature Level to: " + temperature + "Celsius");
        }

        void setTemperature(double temperature, String mode){
            this.temperature = temperature;
            this.mode = mode;
            System.out.println("Set Temperature Level to: " + temperature + "Celsius and Mode to: " + mode);
        }

 }

 class SmartHomeControlller{   
        private Device [] devices;
        
        public SmartHomeControlller (Device[]devices) {
            this.devices = devices;
        }
     
        public void turnAllOn(){
        for (Device device: devices){
            device.turnOn();
        }
    }
        public void turnAllOff(){
            for (Device device: devices){
                device.turnOff();
            }
        } 

        }
    



