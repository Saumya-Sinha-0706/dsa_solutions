class Solution {
    public boolean compare(char a, char b){
        if((a=='{'&&b=='}') ||
           (a=='('&&b==')') ||
           (a=='['&&b==']'))
            return true;

        return false;
    }

    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            char x = s.charAt(i);

            if(x=='(' || x=='{' || x=='['){
                stack.push(x);
                continue;
            }
            else if(x==')' || x=='}' || x==']'){

                if(stack.isEmpty())
                    return false;

                if(compare(stack.peek(), x))
                    stack.pop();
                else
                    return false;
            }
        }

        return stack.isEmpty();
    }
}