// Leetcode 39

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        backtrack(0,candidates,target,ans,list);
        return ans;
    }
    public static void backtrack(int idx, int[] candidates, int target,List<List<Integer>> ans, List<Integer> list){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(idx==candidates.length || target<0) return;

        list.add(candidates[idx]);
        backtrack(idx, candidates,target-candidates[idx],ans,list);
        list.remove(list.size()-1);
        backtrack(idx+1, candidates,target,ans,list);
    }
}