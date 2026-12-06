class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer,ArrayList<Integer>> graph =  new HashMap<>();
        HashMap<Integer,Integer> deg = new HashMap<>();

        for(int arr[] : pairs){
            int u = arr[0];
            int v = arr[1];
            graph.putIfAbsent(u,new ArrayList<>());
            graph.get(u).add(v);
            deg.put(u,deg.getOrDefault(u,0)+1);
            deg.put(v,deg.getOrDefault(v,0)-1);
        }
        int s =  pairs[0][0];

        for(int i : deg.keySet()){
            if(deg.get(i)==1){
                s = i ;
                break;
            }
        }
        int ans [][] = new int[pairs.length ][2];

        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> path = new ArrayList<>();

        st.push(s);
        while(!st.isEmpty()){
            int cur = st.peek();
            if(graph.containsKey(cur)&& !graph.get(cur).isEmpty()){
                ArrayList<Integer> list= graph.get(cur);
                int lstNei = list.removeLast();
                st.push(lstNei);
            }else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);

        for(int i = 0 ;i< pairs.length;i++){
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans ;
        
    }
}