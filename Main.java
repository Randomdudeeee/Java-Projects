import java.util.Scanner;

//change to initialize prices

class Computer {

    String cpu;
    String gpu;
    String mobo;
    String ram;
    String storage;
    String cooler;
    String psu;
    String chasis;

    int pricecpu;
    int pricegpu;
    int pricemobo;
    int priceram;
    int pricestorage;
    int pricecooler;
    int pricepsu;
    int pricechasis;

    int totalprice;

    Computer(String cpu, String gpu, String mobo, String ram, String storage, String cooler, String psu, String chasis) {
        this.cpu=cpu;
        this.gpu=gpu;
        this.mobo=mobo;
        this.ram=ram;
        this.storage=storage;
        this.cooler=cooler;
        this.psu=psu;
        this.chasis=chasis;
    }

    void setA() {
        pricecpu=7000;
        pricegpu=0;
        pricemobo=5000;
        priceram=3000;
        pricestorage=4000;
        pricecooler=0;
        pricepsu=1500;
        pricechasis=1000;
        totalprice = pricecpu + pricegpu + pricemobo + priceram + pricestorage + pricecooler + pricepsu + pricechasis;
    }

    void setB() {
        pricecpu=6000;
        pricegpu=19000;
        pricemobo=5000;
        priceram=4500;
        pricestorage=6000;
        pricecooler=1000;
        pricepsu=1500;
        pricechasis=1000;
        totalprice = pricecpu + pricegpu + pricemobo + priceram + pricestorage + pricecooler + pricepsu + pricechasis;
    }

    void setC() {
        pricecpu=4000;
        pricegpu=13000;
        pricemobo=5000;
        priceram=3000;
        pricestorage=4000;
        pricecooler=1000;
        pricepsu=1500;
        pricechasis=1000;
        totalprice = pricecpu + pricegpu + pricemobo + priceram + pricestorage + pricecooler + pricepsu + pricechasis;
    }

    void setD() {
        pricecpu=4000;
        pricegpu=0;
        pricemobo=3000;
        priceram=2000;
        pricestorage=4000;
        pricecooler=0;
        pricepsu=1500;
        pricechasis=1000;
        totalprice = pricecpu + pricegpu + pricemobo + priceram + pricestorage + pricecooler + pricepsu + pricechasis;
    }

    void setE() {
        pricecpu=9000;
        pricegpu=30000;
        pricemobo=7000;
        priceram=5000;
        pricestorage=4000;
        pricecooler=1000;
        pricepsu=3000;
        pricechasis=2000;
        totalprice = pricecpu + pricegpu + pricemobo + priceram + pricestorage + pricecooler + pricepsu + pricechasis;
    }

    void display() {
        System.out.println(cpu + ", " + gpu + ", " + mobo + ", " + ram + ", " + storage + ", " + cooler + ", " + psu + ", " + chasis);
        System.out.println(pricecpu + ", " + pricegpu + ", " + pricemobo + ", " + priceram + ", " + pricestorage + ", " + pricecooler + ", " + pricepsu + ", " + pricechasis);
        System.out.println(totalprice);
    }

} 

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Computer setA = new Computer("ryzen 5 5600gt","igpu", "b550m ds3h", "16gb_3200", "512gb_nvme", "wraith_cooler", "500w broze+", "woograin");
            Computer setB = new Computer("ryzen 5 5600","4060", "b550m-wifi", "32gb_3200", "1tb_nvme", "air_cooler", "550w silver+", "fishtank_w/_rgb");
            Computer setC = new Computer("ryzen 5 3600","6600", "b550m ds3h", "16gb_3200", "512gb_nvme", "air_cooler", "500w broze+", "woograin");
            Computer setD = new Computer("ryzen 5 3400g","igpu", "b450m-k", "16gb_3200", "512gb_nvme", "wraith_cooler", "500w broze+", "office");
            Computer setE = new Computer("ryzen 5 9600x","9060xt", "b650m ds3h", "32gb_6000", "2tb_nvme", "air_cooler", "800w silver+", "fishtank_w/_rgb");

            System.out.println("what system unit do you want to buy?");
            String choice = scanner.nextLine();
            switch (choice) {
                case "setA" -> {
                    setA.setA();
                    setA.display();
                }
                case "setB" -> {
                    setB.setB();
                    setB.display();
                }
                case "setC" -> {
                    setC.setC();
                    setC.display();
                }
                case "setD" -> {
                    setD.setD();
                    setD.display();
                }
                case "setE" -> {
                    setE.setE();
                    setE.display();
                }
                default -> {
                    System.out.println("pls input only setA to setE");
                }
            }
        }
    }
}
