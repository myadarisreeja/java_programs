package string_advance;

public class RemoveDuplicateLetters {
	public static String remove(String s) {

        int n = s.length();
        int[] last = new int[256];    // last index of each character
        boolean[] used = new boolean[256];
        char[] stack = new char[n];
        int top = -1;

        // store last seen index of each char
        for (int i = 0; i < n; i++) {
            last[s.charAt(i)] = i;
        }

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            // if already used in result, skip
            if (used[ch]) continue;

            // stack top char > current char  
            // AND stack top appears again later → we can remove it
            while (top >= 0 && stack[top] > ch && last[stack[top]] > i) {
                used[stack[top]] = false;
                top--;
            }

            // push current char
            stack[++top] = ch;
            used[ch] = true;
        }

        // build string from stack
        String ans = "";
        for (int i = 0; i <= top; i++) {
            ans += stack[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(remove("cbacdcbc"));
    }
}
