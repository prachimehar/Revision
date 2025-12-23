package Array;

public class TwoWheelerAndFourWheeler {
    static void main() {

        int totalVehicles = 200;
        int totalWheels = 540;

        int fourWheeler = (totalWheels - 2 * totalVehicles) / 2;
        int twoWheeler = totalVehicles - fourWheeler;

        System.out.println("Number of four wheeler are "+ fourWheeler);
        System.out.println("Number of two wheeler are "+ twoWheeler);
    }
}
