class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        solve(n,k,1,current,result);
        return result;
        
    }
    void solve(int n,int k,int start,List<Integer> current, List<List<Integer>> result){
        //base condotion
        if(current.size() == k){
            result.add(new ArrayList<>(current)); //saves copy of the current
            return;
        }

        for(int i = start;i<=n;i++){
            //Add
            current.add(i);
            //explore
            solve(n,k,i+1,current,result);
            //undo
            current.remove(current.size()-1);
        }
    }
}