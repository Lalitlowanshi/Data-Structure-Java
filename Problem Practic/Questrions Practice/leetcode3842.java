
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






// Another Solution.........



// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         int n = bulbs.size();
//         HashMap<Integer, Integer> map = new HashMap<>();
//         List<Integer> ans = new LinkedList<>();

//         for(int i=0; i<n; i++){
//             map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0)+1);
//         }
        
//         for(Map.Entry<Integer, Integer> e : map.entrySet()){
//             if(e.getValue() % 2 != 0){
//                 ans.add(e.getKey());
//             }
//         }
//         Collections.sort(ans);
//         return ans;
//     }
// }
