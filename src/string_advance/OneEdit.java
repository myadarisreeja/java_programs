package string_advance;

public class OneEdit {
	public static boolean oneEdit(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();

        // manual absolute difference
        int diff = n1 - n2;
        if (diff < 0) diff = -diff;
        if (diff > 1) return false;

        int i = 0, j = 0;
        int edits = 0;

        while (i < n1 && j < n2) {

            if (s1.charAt(i) == s2.charAt(j)) {
                i++;
                j++;
            } else {
                edits++;
                if (edits > 1) return false;

                if (n1 > n2) {
                    i++;          // delete from s1
                } 
                else if (n2 > n1) {
                    j++;          // insert into s1
                } 
                else { 
                    i++; j++;     // replace
                }
            }
        }

        if (i < n1 || j < n2) edits++;

        return edits <= 1;
    }

    public static void main(String[] args) {
        System.out.println(oneEdit("pale", "ple"));  // true
        System.out.println(oneEdit("pale", "bale")); // true
        System.out.println(oneEdit("pale", "bake")); // false
    }
}
