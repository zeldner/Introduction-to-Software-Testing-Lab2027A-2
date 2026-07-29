import java.util.ArrayList;
/**
 * This class represents shared data that can be accessed and modified by multiple threads.
 */
public class SharedData {
    private ArrayList<Integer> array;
    private boolean[] winArray;
    private boolean flag;
    private final int b;
    /**
     * Constructs a new instance of SharedData with the given array and value b.
     *
     * @param array an ArrayList of integers representing shared data
     * @param b       an integer representing a constant value used in calculations
     */
    public SharedData(ArrayList<Integer> array, int b) {
        this.array = array;
        this.b = b;
        this.winArray = new boolean[array.size()];
    }
    /**
     * Returns the winArray.
     *
     * @return the winArray
     */
    public boolean[] getWinArray() { return winArray; }
    /**
     * Sets the winArray to the given value.
     *
     * @param winArray the new value of winArray
     */
    public void setWinArray(boolean[] winArray) { this.winArray = winArray; }
    /**
     * Returns the array.
     *
     * @return the array
     */
    public ArrayList<Integer> getArray() { return array; }
    /**
     * Returns the constant value b.
     *
     * @return the value of b
     */
    public int getB() { return b; }
    /**
     * Returns the flag.
     *
     * @return the flag
     */
    public boolean getFlag() { return flag; }
    /**
     * Sets the flag to the given value.
     *
     * @param flag the new value of flag
     */
    public void setFlag(boolean flag) { this.flag = flag; }
}