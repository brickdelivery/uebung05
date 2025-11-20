package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray = {1, 7, 3, 4, 5, 6};

        int[] tempArray = new int[myArray.length];

        for (int i = 0; i < myArray.length; i++)
            tempArray[i] = myArray[myArray.length - i - 1];

        for (int i = 0; i < myArray.length; i++)
            myArray[i] = tempArray[i];

        for (int i = 0; i < myArray.length; i++)
            System.out.print(myArray[i] + " ");


    }
}
