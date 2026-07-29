class Solution {

    public int[][] merge(int[][] intervals) {

        // Sort intervals based on starting value
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        // Start with first interval
        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            // Overlap
            if (intervals[i][0] <= current[1]) {

                current[1] = Math.max(
                    current[1],
                    intervals[i][1]
                );

            } else {

                // No overlap
                result.add(current);
                current = intervals[i];
            }
        }

        // Add final interval
        result.add(current);

        return result.toArray(new int[result.size()][]);
    }
}