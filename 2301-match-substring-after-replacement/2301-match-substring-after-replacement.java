// class Solution {
//     public boolean matchReplacement(String s, String sub, char[][] mappings) {
//         int n=sub.length();
//         for(int i=0;i<n;i++){
//             char sub_char=sub.charAt(i);
//             for(int j=0;j<s.length();j++){
//                 if(s.charAt(j)==sub_char ){
//                     if (check(s, sub, i, j, mappings, n)) {
//                         return true;
//                     }
//                 }
//             }
//         }
//         return false;
//     }
//     public boolean check(String s, String sub, int i, int j, char[][] mappings, int n){
//         int s_start=j-i;
//         int s_end=s_start+n;
//         int sub_start=0;
//         if (s_start < 0 || s_end > s.length()) {
//             return false;
//         }
//         for(int m=s_start;m<s_end;m++){
//             if(s.charAt(m)!=sub.charAt(sub_start)){
//                 boolean found=false;
//                 for(int k=0;k<mappings.length;k++){
//                     if(mappings[k][0]==sub.charAt(sub_start) && mappings[k][1]==s.charAt(m)){
//                         found=true;
//                         break;
//                     }
//                 }
//                 if(!found)return false;
//             }
//             sub_start++;
//         }
//         return true;
//     }
// }
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = sub.length();
        int sLen = s.length();

        // 1. O(1) mapping lookup table
        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }

        // 2. Track window starting indices (j - i) already checked
        boolean[] visited = new boolean[sLen];

        for (int i = 0; i < n; i++) {
            char sub_char = sub.charAt(i);
            for (int j = 0; j < sLen; j++) {
                char s_char = s.charAt(j);
                
                if (s_char == sub_char || (i == 0 && canMap[sub_char][s_char])) {
                    int s_start = j - i;
                    
                    // Only run check() if bounds are valid and we haven't tested s_start yet
                    if (s_start >= 0 && s_start + n <= sLen && !visited[s_start]) {
                        visited[s_start] = true;
                        if (check(s, sub, s_start, canMap, n)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean check(String s, String sub, int s_start, boolean[][] canMap, int n) {
        int s_end = s_start + n;
        int sub_start = 0;

        for (int m = s_start; m < s_end; m++) {
            char s_char = s.charAt(m);
            char sub_char = sub.charAt(sub_start);

            if (s_char != sub_char && !canMap[sub_char][s_char]) {
                return false;
            }
            sub_start++;
        }
        return true;
    }
}
