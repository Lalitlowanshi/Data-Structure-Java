class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = -1;
        int secondLarge = -1;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch-'0';
                if(num > max){
                    secondLarge = max;
                    max = num;
                }
                else if(num == max){
                    continue;
                }
                else if(num > secondLarge){
                    secondLarge = num;
                }
            }
        }
        return secondLarge;
    }
}


// Using HashSet...

// class Solution {
//     public int secondHighest(String s) {
//         int n = s.length();
//         HashSet<Integer> set = new HashSet<>();

//         for(int i=0; i<n; i++){
//             if(Character.isDigit(s.charAt(i))){
//                 set.add(s.charAt(i)-'0');
//             }
//         }
//         int max = -1;
//         int secondLarge = -1;
//         for(int e : set){
//             if(e > max){
//                 secondLarge = max;
//                 max = e;
//             }
//             else if(e > secondLarge){
//                 secondLarge = e;
//             }
//         }
//         return secondLarge;
//     }
// }
