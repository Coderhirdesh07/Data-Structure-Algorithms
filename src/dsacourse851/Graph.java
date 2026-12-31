package dsacourse851;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Graph {
    public static void main(String[] args) {

    }

    public static void bfs(int start,ArrayList<ArrayList<Integer>> list,boolean[] vis){
        Queue<Integer> q1 = new LinkedList<>();
        q1.add(start);
        vis[start] = true;

        while(!q1.isEmpty()){
            int edg = q1.peek();
            q1.remove();
            for(int it:list.get(edg)){
                if(vis[it]==false){
                    q1.add(it);
                    vis[it] = true;
                }
            }
        }

    }
    public static void dfs(int node, ArrayList<ArrayList<Integer>> list,boolean[] vis) {
        vis[node] = true;

        for(int it:list.get(node)){
            if(vis[it]==false){
                dfs(it,list,vis);
            }
        }

    }

    public static int question_6(int[][] matrix,int v){
        int n = matrix.length;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        boolean[] vis = new boolean[v];
        for(int i=0;i<n;i++){
            int u = matrix[i][0];
            int vi = matrix[i][1];

            list.get(u).add(vi);
            list.get(vi).add(u);
        }
        int count = 0;
        for(int i=0;i<v;i++){
            if(vis[i]==false){
                dfs(i,list,vis);
                count++;
            }
        }

        return count;

    }

    public static int question_7(int pods,int n,int[][] connections,int q,int[] queries){
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for(int i=1;i<=pods;i++){
            list.add(new ArrayList<>());
        }
        boolean[] vis = new boolean[pods+1];
        for(int i=0;i<n;i++){
            int u = connections[i][0];
            int v = connections[i][1];
            list.get(u).add(v);
            list.get(v).add(u);
        }
        return 0;

    }
}
