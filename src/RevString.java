public class RevString {
    public static void main(String[] args) {
        String s="HelloWorld!";
        int len = s.length();
        String reversed = "";
                for (int i = s.length() - 1; i >= 0; i--) {
                    reversed = reversed + s.charAt(i);
                }
                System.out.println(reversed); //expected O/P "!dlroWolleH"
            }
        }

