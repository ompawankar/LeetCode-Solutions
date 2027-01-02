class Solution {
    public int secondHighest(String s) {
      HashSet<Integer> set = new HashSet<>();
     for(int i = 0; i < s.length(); i++) {
            if(Character.isDigit(s.charAt(i))) {
                int num = s.charAt(i) - '0';
                set.add(num);
            }
        }
      if(set.size()<2){
        return -1;
      }
      int max=-1;
      int secmax=-1;
     for(int next:set){
        if(next>max){
            secmax=max;
            max=next;
        }
        else if(next>secmax){
            secmax=next;
        }
     }
     return secmax;
    }
}
