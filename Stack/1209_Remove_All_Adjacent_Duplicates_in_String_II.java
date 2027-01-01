class Solution {
    public String removeDuplicates(String s, int k) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        Stack<Integer> count = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (stack.isEmpty() || stack.peek() != s.charAt(i)) {
                stack.push(s.charAt(i));
                count.push(1);
            } else if (stack.peek() == s.charAt(i)) {
                int x = count.pop();
                count.push(x + 1);
                if (count.peek() == k) {
                    stack.pop();
                    count.pop();
                }
            }
        }
        while (!stack.isEmpty()) {
            char c = stack.pop();
            int n = count.pop();
            for (int i = 0; i < n; i++) {
                sb.append(c);
            }
            // for loop becase for ex aab for k=3 stack has ba where b has count 1 and a has 2 so for loop is used to append twice 
        }
        return sb.reverse().toString();

    }
}
