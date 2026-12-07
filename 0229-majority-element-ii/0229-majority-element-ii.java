class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        HashMap<Integer,Integer> map1=new HashMap<>();
        int times=(nums.length)/3;
        int n=nums.length;
        for(int num:nums){
            map1.put(num,map1.getOrDefault(num,0)+1);
        }
        for(int num:nums){
            if(map1.get(num)>times){
                if(!list.contains(num)){
                    list.add(num);
                }
            }
        }
        return list;
    }
}