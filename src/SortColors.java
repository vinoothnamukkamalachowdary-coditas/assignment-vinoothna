class SortColors {
    public static void main(String[] args) {

        int[] colors = {2, 0, 2, 1, 1, 0};

        // simple sorting using swapping
        for (int i = 0; i < colors.length; i++) {
            for (int j = i + 1; j < colors.length; j++) {

                // if current element is bigger, swap
                if (colors[i] > colors[j]) {

                    int temp = colors[i];   // store value in temp
                    colors[i] = colors[j];  // assign smaller value
                    colors[j] = temp;       // put temp value back
                }
            }
        }

        // print sorted colors
        for (int c : colors) {
            System.out.print(c + " ");
        }
    }
}