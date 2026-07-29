import java.util.ArrayList;
/**
 * Class that implements Runnable to check an ArrayList<Integer> for a specific condition.
 */
public class ThreadCheckArray implements Runnable {
    private boolean flag;
    private boolean winArray[];
    SharedData sd;
    ArrayList<Integer> arrayList;
    int b;
    /**
     * Constructor for the ThreadCheckArrayList class.
     *
     * @param sd The SharedData object to use
     */
    public ThreadCheckArray(SharedData sd) {
        this.sd = sd;
        synchronized (sd) {
            arrayList = new ArrayList<>(sd.getArray());
            b = sd.getB();
        }
        winArray = new boolean[sd.getWinArray().length];
    }

    /**
     * Recursive method that checks for a specific condition in the ArrayList<Integer>.
     *
     * @param n The current index of the ArrayList<Integer>
     * @param b The remaining value to check for
     */
    void rec(int n, int b) {
        synchronized (sd) {
            if (sd.getFlag()) return;
        }
        if (n == 1) {
            if(b == 0 || b == arrayList.get(n-1)) {
                flag = true;
                synchronized (sd) { sd.setFlag(true); }
            }
            if (b == arrayList.get(n-1)) winArray[n-1] = true;
            return;
        }

        rec(n-1, b - arrayList.get(n-1));
        if (flag) winArray[n-1] = true;
        synchronized (sd) {
            if (sd.getFlag()) return;
        }
        rec(n-1, b);
    }

    /**
     * The run method that checks the ArrayList<Integer> for the specific condition.
     */
    public void run() {
        if (arrayList.size() != 1)
            if (Thread.currentThread().getName().equals("thread1"))
                rec(arrayList.size()-1, b - arrayList.get(arrayList.size() - 1));
            else
                rec(arrayList.size()-1, b);
        if (arrayList.size() == 1)
            if (b == arrayList.get(0) && !flag) {
                winArray[0] = true;
                flag = true;
                synchronized (sd) { sd.setFlag(true); }
            }
        if (flag) {
            if (Thread.currentThread().getName().equals("thread1"))
                winArray[arrayList.size() - 1] =  true;
            synchronized (sd) { sd.setWinArray(winArray); }
        }
    }
}