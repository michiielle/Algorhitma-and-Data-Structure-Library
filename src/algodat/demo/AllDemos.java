package algodat.demo;

/**
 * Sequential runner executing every module demo in the Algodat library.
 */
public class AllDemos {
    public static void main(String[] args) {
        System.out.println("########################################");
        System.out.println("#   ALGODAT JAVA 17+ FULL DEMO SUITE   #");
        System.out.println("########################################\n");

        LinkedListDemo.main(args);
        System.out.println();
        SortingDemo.main(args);
        System.out.println();
        StackDemo.main(args);
        System.out.println();
        QueueDemo.main(args);
        System.out.println();
        TreeDemo.main(args);
        System.out.println();
        GraphDemo.main(args);

        System.out.println("\n########################################");
        System.out.println("#   ALL DEMOS COMPLETED SUCCESSFULLY   #");
        System.out.println("########################################");
    }
}
