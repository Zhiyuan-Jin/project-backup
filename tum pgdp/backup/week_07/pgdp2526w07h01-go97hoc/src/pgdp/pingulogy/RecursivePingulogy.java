package pgdp.pingulogy;

public class RecursivePingulogy {

    public static long pinguSequenceRec(int n, int p0, int p1, int p2) {
        // TODO 1: Implement the newest penguin sequence using the starting vector p.
        return -1;
    }

    public int pinguF(int n) {
        // TODO 2.1: Implement pinguF. This method should not be static. Don't change the signature.
        return -1;
    }

    public int pinguM(int n) {
        // TODO 2.2: Implement pinguM. This method should not be static. Don't change the signature.
        return -1;
    }

    public static int pinguCode(int n, int m) {
        // TODO 3: Implement pinguCode with the initial values n & m.
        return -1;
    }

    // task 4
    public static String pinguDNA(int f, int m) {
        // TODO 4: Implement pinguDNA for both m & f.
        return null;
    }


    /**
     * For testing change the int value testTask with the
     * corresponding number of the task in the switch stmt below.
     */

    public static void main(String[] args) {
        int testTask = 1;
        switch (testTask) {
            case 1:
                System.out.println("Task 1 example output");
                for (int i = 0; i < 145; i++) {
                    System.out.println(i + ": " + pinguSequenceRec(i, 1, 1, 2));
                }
                break;
            case 2:
                /**
                 * For better testing, pinguF and pinguM are not static.
                 * Hence, you have to initialize a new RecursivePingulogy Object and
                 * call the methods on that instance, as you can see below.
                 */
                RecursivePingulogy rp = new RecursivePingulogy();
                System.out.print("Task 2 example output\npinguF: ");
                System.out.print(rp.pinguF(0));
                for (int i = 1; i < 10; i++) {
                    System.out.print(", " + rp.pinguF(i));
                }
                System.out.print("\npingM: ");
                System.out.print(rp.pinguM(0));
                for (int i = 1; i < 10; i++) {
                    System.out.print(", " + rp.pinguM(i));
                }
                break;
            case 3:
                System.out.println("Task 3 example output");
                for (int i = 0; i < 10; i++) {
                    for (int j = 0; j < 10; j++) {
                        System.out.println(i + ", " + j + ": " + pinguCode(i, j));
                    }
                    System.out.println("----------");
                }
                break;
            case 4:
                System.out.println("Task 4 example output");
                System.out.println("pinguDNA(21, 25) = " + pinguDNA(21, 25));
                break;
            default:
                System.out.println("There are only 4 tasks!");
                break;
        }
    }

}
