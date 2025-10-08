

public class Test {
    int target = 12;

    int[] numbers = {2, 3, 1, 6, 3};

    public static void main(String[] args) {
        boolean found = false;
        Test test = new Test();

        for (int num : test.numbers) {
            if (num == test.target) {
                found = true;
            }
        }
        if (found) {
            System.out.println("found" + test.target);
        } else {
            System.out.println("not found" + test.target);
        }

    }
}

    /*
    public static void main(String[] args) {
        int[] numbers = {2, 3, 1, 6, };
        int target = 5;
        boolean found = false; // flag to track if target is found




        for (int i = 0 ; i < numbers.length; i++){
            if (numbers[i] == target) {
                System.out.println("target " + target + " found at index" + i);
                found = true;

            }
        }
        System.out.println("not found" + target);

    }

}

*/
