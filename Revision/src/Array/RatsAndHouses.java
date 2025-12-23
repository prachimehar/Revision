package Array;

import java.util.Scanner;

public class RatsAndHouses {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rats ");
        int rats = sc.nextInt();

        System.out.println("Enter number of units ");
        int units = sc.nextInt();

        System.out.println("Enter number of house ");
        int n = sc.nextInt();

        System.out.println("Enter values in array");
        int[] arr = new int[n];
        for(int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Number of house where food can be sufficient ");
        int numberOfHouse = ratsAndItsFood(arr,rats,units,n);
        System.out.println(numberOfHouse);

    }
    public static int ratsAndItsFood(int[] arr,int rats,int units, int n){

        int food = rats * units;
        int sum = 0;
        int c = 0;

        if(arr.length <= 0){
            return -1;
        }

        for(int i = 0; i< arr.length; i++){
            if(sum >= food){
                break;
            }
            sum += arr[i];
            c++;
        }

        if(sum < food){
            return 0;
        }

        return c;
    }
}
