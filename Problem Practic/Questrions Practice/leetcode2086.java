
class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Left side already has a bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Place bucket on right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Place bucket on left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // No possible position
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
