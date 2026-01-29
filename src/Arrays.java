public class Arrays {

    public static void main(String[] args) {

        int number = 10;

        int[] numbers = new int[5];

        System.out.println(numbers[0]);

        numbers[0] = 15;
        numbers[1] = 20;
        numbers[2] = 25;
        numbers[3] = 30;
        numbers[4] = 35;

        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
        System.out.println(numbers[4]);

        for(int i=0; i<numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        int[] oneDimensionalArray = {12, 49, 922};
        System.out.println(oneDimensionalArray[1]);

        int[][] multiDimensionalArray = {{12, 49, 922}, {23, 56, 78, 12}, {12, 34, 56}};

        System.out.println(multiDimensionalArray[1][3]);
        System.out.println(multiDimensionalArray[2][1]);

        double[][] doublearray = new double[4][2];

        doublearray[3][1] = 2.6;
        System.out.println(doublearray[3][1]);

        for(int array=0; array<multiDimensionalArray.length; array++) {
            for(int item=0; item<multiDimensionalArray[array].length; item++) {
                System.out.print(multiDimensionalArray[array][item] + "\t");
            }
            System.out.println();
        }
    }
}

