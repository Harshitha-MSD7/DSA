class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        // Building Adjacency List
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i< s.length(); i++){
            adj.add(new ArrayList<>());
        }
        for(List<Integer> pair : pairs){
            int u = pair.get(0);
            int v = pair.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // bfs traversal to know which components are connected 
        
        HashSet<Integer> visited = new HashSet<>();
        char[] ans = new char[s.length()];

        for(int i = 0; i< s.length(); i++){
            if(! visited.contains(i)){
                int[] freq = new int[26];
                List<Integer> indices = bfs(adj, visited, i, s, freq);

                Collections.sort(indices);
                int ptr = 0;

                for(int j = 0; j<26; j++){
                    while(freq[j] > 0){
                        ans[indices.get(ptr)] = (char) ('a' + j);
                        freq[j]--;
                        ptr++;
                        
                    }
                }
            }
        }
        return new String(ans);
    }

    private List<Integer> bfs(List<List<Integer>> adj, HashSet<Integer> visited, int i, String s, int[] freq){

        List<Integer> indices = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        visited.add(i);
        q.add(i);

        while(! q.isEmpty()){
            int node = q.poll();
            indices.add(node);
            freq[s.charAt(node) - 'a']++;

            for(int nei : adj.get(node)){
                if(! visited.contains(nei)){
                    visited.add(nei);
                    q.add(nei);
                }
            }
        }

        return indices;
    }

}