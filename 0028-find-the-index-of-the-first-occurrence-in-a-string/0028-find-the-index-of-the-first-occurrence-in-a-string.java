// class Solution {
//     public int strStr(String haystack, String needle) {
//         if (needle.length() == 0)return 0;
//         int idx=0;
//         boolean flag=false;
//         int cnt=-1;
//         for(int i=0;i<haystack.length();i++){
//             int first=haystack.charAt(i);
//             if(first==needle.charAt(idx)){
//                 if(flag==false){
//                     cnt=i;
//                     flag=true;
//                 }
//                 idx++;
//                 if(idx==needle.length())return cnt;
//             }
//             else{
//                 if(flag)i=cnt;
//                 flag=false;
//                 idx=0;
//             }
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int strStr(String haystack, String needle) {
//         int n1=needle.length();
//         int n2=haystack.length();
//         int[] pi=new int[n1+1];
//         int k=0;
//         pi[1]=0;
//         for(int q=2;q<=n1;q++){
//             while(k>0 && needle.charAt(q-1)!=needle.charAt(k))k=pi[k];
//             if(needle.charAt(q-1)==needle.charAt(k))k=k+1;
//             pi[q]=k;
//         }
//         int q=0;
//         for(int i=1;i<=n2;i++){
//             while (q > 0 && needle.charAt(q) != haystack.charAt(i - 1)) {
//                 q = pi[q];
//             }
//             if(needle.charAt(q) == haystack.charAt(i - 1))q++;
//             if(q==n1){
//                 return i-n1;
//             }
//         }
//         return -1;
//     }
// }

class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == m) {
                return i; // All characters matched
            }
        }
        return -1;
    }
}
