class LargeAndSmall {
    public static void main(String[] args) {
        //Array Declaration
        int arr[] = {4, 6, 3, 8, 1};
        //Initializing small and large values
        int small = arr[0], large = arr[0];
        //Conditional Statement
        for (int num : arr) {
            //Checking for the required elements
            if (num < small) small = num;
            if (num > large) large = num;
        }
        //Printing them
        System.out.println("Smallest in Array:" + small);
        System.out.println("Largest in Array:" + large);
    }
}