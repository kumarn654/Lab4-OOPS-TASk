package LAB04;

public class GarbageCollection {
    int price;
    GarbageCollection(){   //default constructor

    }
    public static void main(String[] args) {
        GarbageCollection G1 = new GarbageCollection();
        G1 = null;

        System.gc();
        GarbageCollection G2 = new GarbageCollection();
        G2 = null;
        System.gc();

        GarbageCollection G3 = new GarbageCollection();
        G3 = null;
        System.gc();   // removes the memory


    }
}
