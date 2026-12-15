class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder sb = new StringBuilder(a);
        int cnt = 1;
        while (sb.length() < b.length()) {
            sb.append(a);
            cnt++;
        }
        if (subset(sb.toString(), b)) {
            return cnt;
        }
        sb.append(a);
        if (subset(sb.toString(), b)) {
            return cnt + 1;
        }
        return -1;
    }

    public boolean subset(String haystack, String needle) {
        int n1=needle.length();
        int n2=haystack.length();
        int[] pi=new int[n1+1];
        int k=0;
        pi[1]=0;
        for(int q=2;q<=n1;q++){
            while(k>0 && needle.charAt(q-1)!=needle.charAt(k))k=pi[k];
            if(needle.charAt(q-1)==needle.charAt(k))k=k+1;
            pi[q]=k;
        }
        int q=0;
        for(int i=1;i<=n2;i++){
            while (q > 0 && needle.charAt(q) != haystack.charAt(i - 1)) {
                q = pi[q];
            }
            if(needle.charAt(q) == haystack.charAt(i - 1))q++;
            if(q==n1){
                return true;
            }
        }
        return false;
    }

}