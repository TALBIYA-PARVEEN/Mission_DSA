// class Solution {
//     public int networkDelayTime(int[][] times, int n, int k) {
//         int nsize=times.length;
//         HashMap<Integer,List<int[]>> map=new HashMap<>();
//         for(int i=0;i<nsize;i++){
//             map.computeIfAbsent(times[i][0],o-> new ArrayList<>()).add(new int[]{times[i][1],times[i][2]});
//         }
//         int[] dist = new int[n+1];
//         Arrays.fill(dist, Integer.MAX_VALUE);
//         dist[k] = 0;
//         TreeSet<int[]> set = new TreeSet<>((a, b) -> {
//             if (a[1] != b[1]) {
//                 return Integer.compare(a[1], b[1]);
//             }
//             return Integer.compare(a[0], b[0]);
//         });
//         set.add(new int[]{k, 0});
//         while(!set.isEmpty()){
//             int[] curr = set.pollFirst();
//             int u = curr[0];

//             for (int[] edge : map.getOrDefault(u, Collections.emptyList())) {
//                 int v = edge[0];
//                 int weight = edge[1];

//                 if (dist[u] + weight < dist[v]) {
//                     if (dist[v] != Integer.MAX_VALUE) {
//                         set.remove(new int[]{v, dist[v]});
//                     }
//                     dist[v] = dist[u] + weight;
//                     set.add(new int[]{v, dist[v]});
//                 }
//             }
//         }
//         int maxTime = 0;
//         for (int i = 1; i <= n; i++) {
//             if (dist[i] == Integer.MAX_VALUE) {
//                 return -1;
//             }
//             maxTime = Math.max(maxTime, dist[i]);
//         }
//         return maxTime;
//     }
// }

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int nsize = times.length;
        HashMap<Integer, List<int[]>> map = new HashMap<>();
        for (int i = 0; i < nsize; i++) {
            map.computeIfAbsent(times[i][0], o -> new ArrayList<>())
               .add(new int[]{times[i][1], times[i][2]});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // 1. Order strictly by distance (a[1]); no tie-breaker needed
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{k, 0});

        while (!pq.isEmpty()) {
            // 2. Use poll() instead of pollFirst()
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            // 3. Skip stale entries since we don't remove old pairs eagerly
            if (d > dist[u]) {
                continue;
            }

            for (int[] edge : map.getOrDefault(u, Collections.emptyList())) {
                int v = edge[0];
                int weight = edge[1];

                if (dist[u] + weight < dist[v]) {
                    // 4. Simply update distance and push the new pair (no remove needed)
                    dist[v] = dist[u] + weight;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            maxTime = Math.max(maxTime, dist[i]);
        }
        return maxTime;
    }
}











// class Solution {
//     public int networkDelayTime(int[][] times, int n, int k) {
//         int t=times.length;
//         Map<Integer,List<int[]>> map=new HashMap<>(); 
//         for(int i=0;i<t;i++){
//             int u=times[i][0];
//             int v=times[i][1];
//             int w=times[i][2];
//             map.computeIfAbsent(u, o -> new ArrayList<>()).add(new int[]{v, w});

//         }
//         int[] dist=new int[n+1];
//         for(int i=1;i<=n;i++){
//             dist[i]=Integer.MAX_VALUE;
//         }
//         dist[k]=0;
//         dfs(dist,map,k,0);
//         int max=0;
//         for(int i=1;i<=n;i++){
//             if(dist[i]==Integer.MAX_VALUE)return -1;
//             max=Math.max(max,dist[i]);
//         }
//         return max;
//     }
//     public void dfs(int[] dist,Map<Integer,List<int[]>> map,int start,int time){
//         List<int[]> adj=map.get(start);
//         if(adj==null)return;
//         for(int i=0;i<adj.size();i++){
//             int[] curr=adj.get(i);
//             if(time+curr[1]<dist[curr[0]]){
//                 dist[curr[0]]=curr[1]+time;
//                 dfs(dist,map,curr[0],time+curr[1]);
//             }
//         }
//         return;
//     }
// }