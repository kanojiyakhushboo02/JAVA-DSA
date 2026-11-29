import java.util.*;

public class MinimumIndex {

    public static void main(String args[]) {

      String list1[] = {"A", "B", "C", "D"};

String list2[] = {"B", "A", "D", "C"};

        // Step 1: Create HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // Step 2: Store elements and their indexes
        for(int i = 0; i < list1.length; i++) {

            map.put(list1[i], i);

        }

        // Step 3: Initialize minimum sum
        int minSum = Integer.MAX_VALUE;

        // Step 4: Create result list
        ArrayList<String> result = new ArrayList<>();

        // Step 5: Traverse second array
        for(int j = 0; j < list2.length; j++) {

            if(map.containsKey(list2[j])) {

                int sum = map.get(list2[j]) + j;

                if(sum < minSum) {

                    minSum = sum;

                    result.clear();

                    result.add(list2[j]);

                }

                else if(sum == minSum) {

                    result.add(list2[j]);

                }

            }

        }

        System.out.println(result);

    }
}