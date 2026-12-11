
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        int i0 = 0;
        int i1 = 0;
        int j = 0;

        while (i1 < m && j < n) {

            if (s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            i1 = Math.max(i1, i0 + 1);

            if (s.charAt(i0) == t.charAt(j)) {
                i0++;
            }

            j++;
        }

        return i1 == m;
    }
}


// Below Solution having Logical mistake....

// Gives Wrong output for given Test Case...

// Input
// s = "zz"
// t = "zyayb"
// Output : false
// Expected : true


// class Solution {
//     public boolean canMakeSubsequence(String s, String t) {
//         int n = s.length();
//         int m = t.length();

//         if(n > m){
//             return false;
//         }

//         int idx = 0;
//         int count = 0;

//         for(int i=0; i<n; i++){
//             boolean toggle = false;
//             for(int j=idx; j<m; j++){
//                 if(s.charAt(i) == t.charAt(j)){
//                     idx = j+1;
//                     toggle = true;
//                     break;
//                 }
//             }
//             if(!toggle && count >= 1){
//                 System.out.println(count);
//                 return false;
//             }
//             else if(!toggle){
//                 count++;
//             }
//         }
//         return true;
//     }
// }
