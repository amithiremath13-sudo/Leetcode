class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        solve(nums,0,current,result);

        return result;
    }
    void solve(int nums[],int index,List<Integer> current,List<List<Integer>> result){
        //base condition
        if(index == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        //Include
        current.add(nums[index]);
        solve(nums,index+1,current,result);

        //Undo
        current.remove(current.size()-1);

        //exclude
        solve(nums,index+1,current,result);
    }
}