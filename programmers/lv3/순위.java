import java.util.*;

class Solution {
    public int solution(int n, int[][] results) {
        List<List<Integer>> win = new ArrayList<>(n+1);
        List<List<Integer>> lose = new ArrayList<>(n+1);
        
        for(int i = 0; i <= n; i++){
            win.add(new ArrayList<>());
            lose.add(new ArrayList<>());
        }
        
        for(int[] r : results){
            int a = r[0];
            int b = r[1];
            win.get(a).add(b);
            lose.get(b).add(a);
        }
        
        int answer = 0;
        for(int i = 0; i<= n; i++){
            int winCount = bfs(i,n,win);
            int loseCount = bfs(i,n,lose);
            
            if(winCount + loseCount == n-1){
                answer++;
            }
        }
        return answer;
    }
    
    public int bfs(int i, int n, List<List<Integer>> graph){
        boolean[] visited = new boolean[n+1];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        
        visited[i] = true;
        q.add(i);
        
        int count = 0;
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int next: graph.get(cur)){
                if(!visited[next]){
                    visited[next] = true;
                    q.add(next);
                    count++;
                }
            }
        }
        return count;
    }
}