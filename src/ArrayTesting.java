import java.util.Random;
public class ArrayTesting {
    public static void main(String[] args) {
        // An array of five values, initialized in a loop

        int[] dataPoints = new int[30];
        for (int i = 0; i < dataPoints.length; i++) {
            Random rnd = new Random();
            int val = rnd.nextInt(50) + 1;  // gives a value from 1 to 50
            dataPoints[i] = val;
            //int index = rnd.nextInt(dataPoints.length); //gives a random valid index on myArray
        }
        int total = 0;
        for (int element : dataPoints) {
            System.out.print(element + "|");
            total = total + element;
        }
        System.out.println();
        System.out.print("The sum of the random array dataPoints is: " + total + ".");
        System.out.print(" ");
        System.out.print("The average of the random array dataPoints is: " + total / 30 + ".");
    }
}





