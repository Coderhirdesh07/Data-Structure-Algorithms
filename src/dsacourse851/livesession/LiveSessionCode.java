package dsacourse851.livesession;

import java.util.*;

public class LiveSessionCode {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,2,2,2,4,4,4,5};
        int res = rippling(arr,2);
        System.out.println(res);

    }
    // find no of pairs such that product is perfect square
    public static int bruteforce_google_swe2_interview(int[] arr,int n){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int product = arr[i] * arr[j];
                int sq_root  = (int) Math.sqrt((double) product);
                int res = sq_root*sq_root;
                if(res == product) count++;
            }
        }
        return count;
    }
    // Codeforces problem E round 1107
//    public static int codeforces_problem_e(){
//
//    }

    // find the largest maximum palidrome  subarray sum
    public static int leetcode_question_4(int[] arr,int n){
        int sum = 0;
        for(int i=0;i<n;i++){
            int curSum  = 0;
            for(int j=i;j<n;j++){
                curSum+=arr[j];
                boolean isPalidrome = helper(arr,n,i,j);
                if(isPalidrome){
                    sum = Math.max(curSum,sum);
                }
            }
        }
        return sum;
    }
    public static boolean helper(int[] arr,int n,int start,int end){
        int i = start;
        int j = end;
        while(i<=j){
            if(arr[i]!=arr[j]) return false;
            i++;
            j--;
        }
        return true;
    }

    public static void leetcode_contest_question_4_optimised(int[] arr,int n) {

        int[] pSum = prefixSum(arr);
        int[] palidromeArray = manacher(arr);

        int max = -1;
        int j = 1;
        int m = palidromeArray.length;
        for(int i=0;i<m;i++){
            int left = j-palidromeArray[i]+1;
            int right = j+palidromeArray[i]+1;
            int sum = 0;
            sum+=pSum[right];
            if(left>0){
                sum-=pSum[left-1];
            }

            max = Math.max(max,sum);
            j++;
        }
        System.out.println(max);
    }
    public static int[] manacher_odd(ArrayList<Integer> list){
        int n = list.size();
        int l = 0;
        int r = 1;
        int[] p  = new int[n+2];

        for(int i=1;i<=n;i++){
            if(i<=r){
                p[i] = Math.min(r-i,p[l+(r-i)]);
            }
            while(list.get(i-p[i]) == list.get(i+p[i])){
                p[i]++;
            }
            if(i+p[i] > r){
                l = i-p[i];
                r = i+p[i];
            }
        }
        return p;

    }
    public static int[] manacher(int[] arr){
        ArrayList<Integer> list = new ArrayList<>();
        int n = arr.length;
        list.add(0);
        for(int i=0;i<n;i++){
            list.add(arr[i]);
            list.add(0);
        }
        int[] result = manacher_odd(list);
        return result;
    }
    public static int[] prefixSum(int[] arr){
        int n = arr.length;
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] + arr[i];
        }
        return prefix;
    }

    public static int question_zomato_tree(ArrayList<ArrayList<Integer>> list,int n,int[] value){
         int[] count_of_nodes = new int[n+1];
         boolean[] vis = new boolean[n+1];
         int[] parent = new int[n+1];
         int[] result = new int[n+1];

         question_zomato_tree_dfs(1,n,list,value,count_of_nodes,vis,parent,result);
        int final_ans = 0;
        for(int x:result){
            final_ans+=x;
        }

         return final_ans;
    }

    public static void question_zomato_tree_dfs(int node,int n,ArrayList<ArrayList<Integer>> list,int[] value,int[] count_node,boolean[] vis,int[] parent,int[] result){
        vis[node] = true;

        for(int it:list.get(node)){
            if(!vis[it]){
                parent[it] = node;
                question_zomato_tree_dfs(it,n,list,value,count_node,vis,parent,result);
            }
        }

        for(int it:list.get(node)){
            if(parent[node]!=it){
                count_node[it]++;
            }
        }

        ArrayList<Integer> temp = new ArrayList<>();
        for(int it:list.get(node)){
            if(parent[node]==it){
                int val = n - count_node[node];
                temp.add(val);
            }
            else temp.add(count_node[it]);
        }
        int res = helper(temp);
        result[node] = res;

    }
    public static int helper(ArrayList<Integer> temp){
        int sum = 0;
        int sum_square = 0;
        int sum_cube = 0;
        for(int i=0;i<temp.size();i++){
            int product = temp.get(i)*temp.get(i);
            sum+=temp.get(i);
            sum_square+=product;
            sum_cube+=product*temp.get(i);
        }
        int numerator = sum_cube - 3 * sum * sum_square + 2*sum_cube;
        int ans = numerator/6;
        return ans;
    }

    public static int[] agoda_oa(int[][] queries,int k,int[][] mat){
        int q = queries.length;
        int[] result = range_update_queries_optimized(queries);

        int count = 0;
        int m = mat.length;
        int[] newArray = new int[q];
        for(int i =0;i<q;i++){
            if(result[i]>=k) {
                newArray[i] = 1;
            }
            else newArray[i]=0;
        }

        for(int i=1;i<q;i++){
            newArray[i] += newArray[i-1];
        }

        int[] ans = new int[q];
        // traversing mat
        for(int i=0;i<m;i++){
            int left = mat[i][0];
            int right = mat[i][1];
            if(left!=0){
                ans[i] = newArray[right] - newArray[left-1];
            }
            else ans[i] = newArray[right];
        }
        return ans;
    }
    public static int[] range_update_queries_optimized(int[][] queries){
        int q = queries.length;

        int[] arr = new int[q];
        Arrays.fill(arr,0);

        for(int i=0;i<q;i++){
            int left = queries[i][0];
            int right = queries[i][1];
            arr[left]+=1;
            arr[right+1]-=1;
        }
        int[] prefix = new int[q];
        prefix[0] = arr[0];

        for(int i=1;i<q;i++){
            prefix[i] = prefix[i-1] + arr[i];
        }
        return prefix;
    }
    static class Triplet{
        int row;
        int col;
        int wt;
        Triplet(int row,int col,int wt){
            this.row=row;
            this.col=col;
            this.wt=wt;
        }
    }
    static class Pair{
        int row;
        int col;

        Pair(int row,int col){
            this.row=row;
            this.col=col;
        }

    }
    public static int question(int[][] matrix,int sr,int sc,int dr,int dc){
        int n = matrix.length;
        int m = matrix[0].length;
        HashMap<Pair,Integer> m1 = new HashMap<>();
        int[][] distance = new int[n][m];
        if(matrix[sr][sc] == -1 || matrix[dr][dc]==-1) return -1;

        // stored all elements greater than 0 with their distance in a hashmap
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]>4){
                    Pair p1 = new Pair(i,j);
                    m1.put(p1,matrix[i][j]);
                }
                distance[i][j] = Integer.MAX_VALUE;
            }
        }
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        Queue<Triplet> q1 = new LinkedList<>();
        q1.add(new Triplet(sr,sc,0));

        // bfs
        while(!q1.isEmpty()){
            Triplet triplet = q1.peek();
            q1.remove();
            int r = triplet.row; // get the row
            int c = triplet.col; //  get the col
            int weight = triplet.wt; // get the dist to reach it
            if(r == dr && c == dc) break;
            if(matrix[r][c]>0){
                Pair check = new Pair(r,c);
                // check for special edges
                for(Pair it:m1.keySet()){
                    if(it != check) {
                        int dist = distance[r][c] + matrix[r][c] + m1.get(it);
                        if (distance[it.row][it.col] < dist) {
                            q1.add(new Triplet(it.row,it.col,dist));
                            distance[it.row][it.col] = dist;
                        }
                    }
                }
            }

            for(int i=0;i<4;i++){
                int nrow = r + drow[i];
                int ncol = c + dcol[i];
                // validation
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && matrix[nrow][ncol]!=-1){
                    if(distance[nrow][ncol]< weight + 1){
                        q1.add(new Triplet(nrow,ncol,weight+1));
                        distance[nrow][ncol] = weight + 1;
                    }
                }
            }
        }

        return distance[dr][dc];
    }
    public static int rippling(int[] arr,int k){
        int n = arr.length;
            int maxi = -1;
            for(int i=0;i<n;i++){
                maxi = Math.max(arr[i],maxi);
            }

            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            for(int i=0;i<=maxi;i++) list.add(new ArrayList<>());

            for(int i=0;i<n;i++){
                int val = arr[i];
                int ind = i;
                list.get(val).add(ind);
            }

            int ans = Integer.MIN_VALUE;

            // loop for traversing adj list
            for(int i=0;i<=maxi;i++){
                int i1 = 0;
                int sum = 0;
                int max = -1;
                for(int j=0;j<n;i++){
                    if(j-1>=0){
                        sum+=Math.abs(list.get(i).get(j) - list.get(i).get(j-1) -1);
                    }
                    while(sum>k){
                        if(i1-1>0){
                            sum-=Math.abs(list.get(i).get(i1) - list.get(i).get(i1-1) -1);
                        }
                        i1++;
                    }
                    max = Math.max(max,j-i1+1);
                }
                ans = Math.max(ans,max);

            }
            return ans;
        }

        class TreeNode{
            TreeNode left;
            TreeNode right;
            int leftEdgeWeight;
            int rightEdgeWeight;
            int data;
            public TreeNode(int leftEdgeWeight,int rightEdgeWeight,int data){
                this.data=data;
                this.leftEdgeWeight=leftEdgeWeight;
                this.rightEdgeWeight=rightEdgeWeight;
            }
        }

    //
//    class Pair{
//        int first; // for sunny
//        int second; // for aubray
//    }
//    public class MyClass {
//        public static void main(String args[]) {
//            Scanner sc = new Scanner(System.in);
//            int n = sc.nextInt();
//            int[] a = new int[n];
//            int[] b = new int[n];
//            for(int i=0;i<n;i++){
//                a[i] = sc.nextInt();
//            }
//            for(int i=0;i<n;i++){
//                b[i] = sc.nextInt();
//            }
//
//
//            Pair[] dp1 = new Pair[n]; // when sunny is on left
//            Pair[] dp2 = new Pair[n]; // when aubrey is on left
//            if(a[n-1]>=b[n-1]){
//                dp1[n-1].first = a[n-1];
//                dp1[n-1].second = b[n-1];
//                dp2[n-1].first = b[n-1];
//                dp2[n-1].second = a[n-1];
//            }
//            else{
//                dp1[n-1].first = 0;
//                dp1[n-1].second = 0;
//                dp2[n-1].first =0;
//                dp2[n-1].second=0;
//            }
//
//
//            for(int i=n-2;i>=0;i--){
//                int s1 = a[i] + dp1[i+1].first;
//                int a1 = b[i] + dp1[i+1].second;
//
//                int s2 = 0 + dp2[i+1].first;
//                int a2 = 0 + dp2[i+1].second;
//
//                int d1 = s1-a1;
//                int d2 = s2-a2;
//
//                if(d1>=d2){
//                    dp1[i].first=s1;
//                    dp2[i].second=a1;
//                }
//                else{
//                    dp1[i].first=s2;
//                    dp2[i].second=a2;
//                }
//
//                s1 = b[i] + dp2[i+1].first;
//                a1 = a[i] + dp2[i+1].second;
//                s2 = 0 + dp1[i+1].first;
//                a2 = 0 + dp1[i+1].second;
//                d1 = s1 - a1;
//                d2 = s2-a2;
//                if(d1>=d2){
//                    dp2[i].first = a1;
//                    dp2[i].second=s1;
//                }
//                else{
//                    dp2[i].first = a2;
//                    dp2[i].second = s2;
//                }
//
//            }
//
//
//
//            if(dp1[i].first > dp1[i].second){
//                System.out.println("Sunny");
//            }
//            else if(dp1[i].first < dp1[i].second){
//                System.out.println("Aubrey");
//            }
//            else{
//                System.out.println("Draw");
//            }
//
//        }
//    }


}
