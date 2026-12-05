class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        solve(nums,used,current,result);
        return result;
        
    }
    void solve(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result){
        //base condition
        if(current.size() == nums.length){
            result.add(new ArrayList<>(current)); //saves copy of current
            return;
        }
        //Try every number
        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            //Choose 
            current.add(nums[i]);
            used[i]= true;

            //Explore
            solve(nums,used,current,result);

            //undo
            current.remove(current.size()-1);
            used[i]=false;
        }



    }
}