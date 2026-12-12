interface ParkingCharge {
    double calcCharge();
    void display();
}

class Vehicle {
    String vehiNum;
    String vehiType;
    double parkingHrs;

    Vehicle(String vehiNum, String vehiType, double parkingHrs) {
        this.vehiNum = vehiNum;
        this.vehiType = vehiType;
        this.parkingHrs = parkingHrs;
    }
}

class TwoWheeler extends Vehicle implements ParkingCharge {

    TwoWheeler(String vehiNum, String vehiType, double parkingHrs) {
        super(vehiNum, vehiType, parkingHrs);
    }

    public double calcCharge() {
        if (parkingHrs <= 2.0) {
            return parkingHrs * 20.0;
        } else {
            return (2 * 20.0) + ((parkingHrs - 2) * 10.0);
        }
    }

    public void display() {
        System.out.println("\n2 Wheeler");
        System.out.println("Vehicle number: " + vehiNum);
        System.out.println("Vehicle Type: " + vehiType);
        System.out.println("Parking hours: " + parkingHrs);
        System.out.println("Parking charge: Rs." + calcCharge());
    }
}

class FourWheeler extends Vehicle implements ParkingCharge {

    FourWheeler(String vehiNum, String vehiType, double parkingHrs) {
        super(vehiNum, vehiType, parkingHrs);
    }

    public double calcCharge() {
        if (parkingHrs <= 2.0) {
            return parkingHrs * 50.0;
        } else {
            return (2 * 50.0) + ((parkingHrs - 2) * 30.0);
        }
    }

    public void display() {
        System.out.println("\n4 Wheeler");
        System.out.println("Vehicle number: " + vehiNum);
        System.out.println("Vehicle Type: " + vehiType);
        System.out.println("Parking hours: " + parkingHrs);
        System.out.println("Parking charge: Rs." + calcCharge());
    }
}

class Main {
    public static void main(String[] args) {

        ParkingCharge p;  // Runtime polymorphism

        p = new TwoWheeler("KA01AB5423", "Bike", 5);
        p.display();

        p = new FourWheeler("KA02AB5425", "Car", 6);
        p.display();
        System.out.println("Chinmaye R 1Wn25CS055");
    }
}
