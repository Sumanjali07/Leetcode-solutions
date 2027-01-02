class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> nums = new ArrayList<>();

        for(int i = 0; i < s.length(); i++) {
            if(Character.isDigit(s.charAt(i))) {
                int num = s.charAt(i) - '0';

                if(!nums.contains(num)) {
                    nums.add(num);
                }
            }
        }

        Collections.sort(nums);

        if(nums.size() < 2) {
            return -1;
        }

        return nums.get(nums.size() - 2);
    }
}