class RemoveElem {
    public int removeElement(int[] nums, int val) {

        int k = 0;

        for(int i = 0; i < nums.length; i++) {

            if(nums[i] != val) {

                nums[k] = nums[i];

                k++;
            }
        }

        return k;
    }

    public static void main(String args[]) {

        RemoveElem obj = new RemoveElem();

        int nums[] = {3, 2, 2, 3};

        int val = 3;

        int k = obj.removeElement(nums, val);

        System.out.println("The new length of the array is: " + k);

        System.out.print("The modified array is: ");

        for(int i = 0; i < k; i++) {

            System.out.print(nums[i] + " ");

        }

    }
}