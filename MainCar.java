class Car {
    private String model;
    private String make;
    public static int year;
    
    Car(){}
    public void setmodel(String model) {
        this.model=model;
    }
    public void setmake(String make) {
        this.make=make;
    }
    public String getmodel() {
        return model;
    }
    public String getmake() {
        return make;
    }
    Car(int year) {
        Car.year = year;
    }
    public void start() {
        System.out.println("Starting");
    }
    public void stop() {
        System.out.println("Stopping");
    }
    public static void drive(int speed) {
        System.out.println("The vehicle is driving at " + speed + "kph");
    }
}

public class MainCar {
    public static void main(String[] args) {
        Car VincentEmmanuel = new Car(2012);        
        VincentEmmanuel.setmake("Toyota");
        VincentEmmanuel.setmodel("Innova");
        System.out.println(VincentEmmanuel.getmake() + " " + VincentEmmanuel.getmodel() + " " + Car.year);
        VincentEmmanuel.start();
        Car.drive(50);
        VincentEmmanuel.stop();

        Car Ortega = new Car(2009);
        Ortega.setmake("Tesla");
        Ortega.setmodel("Roadster");
        System.out.println(Ortega.getmake() + " " + Ortega.getmodel() + " " + Car.year);
        Ortega.start();
        Car.drive(60);
        Ortega.stop();

        Car Magaro = new Car(2019);
        Magaro.setmake("Mitsubishi");
        Magaro.setmodel("Montero_Sport");
        System.out.println(Magaro.getmake() + " " + Magaro.getmodel() + " " + Car.year);
        Magaro.start();
        Car.drive(40);
        Magaro.stop();
    }
}
