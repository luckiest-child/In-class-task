import java.util.Scanner;

public class FibonacciSequence {
    //This program displays the first n terms in the fibonacci sequence
    //where n is provided by the user
    public static void main(String[] args) {
        //declaring and initialising variables
        int terms;
        long firstNum = 0;
        long secondNum = 1;
        long total;
        String separator = ", ";
        String sequence = "";

        Scanner scanner = new Scanner(System.in);

        //getting the number of terms and ensuring a valid number is entered
        do {
            System.out.print("Enter a number greater than 0: ");
            terms = scanner.nextInt();
        }   while (terms <= 0);

        if (terms == 1) {
            //in the case of only one term only 0 is outputted
            sequence = String.valueOf(firstNum);
            System.out.println("\nYour sequence is: ");
            System.out.println(sequence);
        } else if (terms == 2) {
            //in the case of two terms, the first and second terms are outputted (0, 1)
            sequence = String.valueOf(firstNum);
            sequence += separator; // this separates the values in the sequence with a comma and a space
            sequence += String.valueOf(secondNum);
            System.out.println("\nYour sequence is: ");
            System.out.println(sequence);
        } else if (terms < 94) {
            //since the largest term which can effectively be printed without wrapping the
            //long type around is the 93rd term, the program only runs up to that term
            sequence = String.valueOf(firstNum);
            sequence += separator;
            sequence += String.valueOf(secondNum);
            for (int i = terms - 2; i > 0; i--) {
                //(i = terms-2) since the first two terms have already been taken care of
                total = firstNum + secondNum;
                firstNum = secondNum;
                secondNum = total;
                sequence += separator;
                sequence += String.valueOf(total);
                }
            System.out.println("\nYour sequence is: ");
            System.out.println(sequence);
        } else { //in the case a number larger than 93 is entered
            System.out.println("Number is too large! Please try anything between 0 and 94");
        }

        scanner.close();
    }
}
