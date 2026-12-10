import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1.");
        int[] weights = new int[3];
        weights[0] = 1;
        weights[1] = 2;
        weights[2] = 3;

        double[] parts = {1.57, 7.654, 9.986};

        int[] summerMonth = {6, 7, 8};

        System.out.println("Задача 2.");
        System.out.println(Arrays.toString(weights));
        System.out.println(Arrays.toString(parts));
        System.out.println(Arrays.toString(summerMonth));

        System.out.println("Задача 3.");
        int weightOne = weights[0];
        int weightTwo = weights[1];
        int weightThree = weights[2];
        System.out.println(weights[2] + ", " + weights[1] + ", " + weights[0]);

        double partOne = parts[0];
        double partTwo = parts[1];
        double partThree = parts[2];
        System.out.println(parts[2] + ", " + parts[1] + ", " + parts[0]);

        int monthOne = summerMonth[0];
        int monthTwo = summerMonth[1];
        int monthThree = summerMonth[2];
        System.out.println(summerMonth[2] + ", " + summerMonth[1] + ", " + summerMonth[0]);

        System.out.println("Задача 4.");
        //int[] weights = new int[3];
        //        weights[0] = 1;
        //        weights[1] = 2;
        //        weights[2] = 3;
        for (int index = 0; index < weights.length; index++) {
            if (weights[index] % 2 != 0) {
                weights[index]++;
            }
        }
        System.out.println(Arrays.toString(weights));
        }
    }