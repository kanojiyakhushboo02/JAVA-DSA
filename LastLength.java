public class LastLength {

    public static int findWordLength(String str) {

        int count = 0;

        for(int i = str.length() - 1; i >= 0; i--) {

            if(str.charAt(i) != ' ') {

                count++;

            } else {

                if(count > 0) {
                    break;
                }
            }
        }

        return count;
    }

    public static void main(String args[]) {

        String str = "Hello, World    ";

        System.out.println(findWordLength(str));
    }
}