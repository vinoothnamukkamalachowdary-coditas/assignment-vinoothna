class MergeIntervals {
    public static void main(String[] args) {

        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};

        // simple sorting based on start time
        for (int i = 0; i < intervals.length; i++) {
            for (int j = i + 1; j < intervals.length; j++) {
                if (intervals[i][0] > intervals[j][0]) {
                    int[] temp = intervals[i];
                    intervals[i] = intervals[j];
                    intervals[j] = temp;
                }
            }
        }

        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            // overlapping case
            if (intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
            }
            // non-overlapping case
            else {
                System.out.println(start + " " + end);
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        System.out.println(start + " " + end);
    }
}