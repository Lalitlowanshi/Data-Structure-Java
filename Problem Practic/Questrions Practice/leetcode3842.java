
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] state = new boolean[101];

        // Toggle bulb states
        for (int bulb : bulbs) {
            state[bulb] = !state[bulb];
        }

        List<Integer> ans = new ArrayList<>();

        // Collect ON bulbs in sorted order
        for (int i = 1; i <= 100; i++) {
            if (state[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}
