import java.util.ArrayList;

public class ListMatrix implements BooleanMatrix {
    private ArrayList<ArrayList<Boolean>> matrix;

    public ListMatrix() {
        reset();
    }

    public final void reset() {
        // Set Matrix to 1 x 1 with false value
        matrix = new ArrayList<>();
        matrix.add(new ArrayList<>());
        matrix.get(0).add(false);
    }

    public int getNumberRows() {
        // Returns the number of rows in matrix.
        return matrix.size();
    }

    public int getNumberCols() {
        // Returns the number of columns.
        return matrix.get(0).size();
    }

    public void set(int row, int col) {
        // Sets the element at the specified position to true. Adds new rows and columns if needed, filled with false. This method should call the BooleanMatrix.put(int row, int col, boolean value) method.
        put(row, col, true);
    }

    public void clear(int row, int col) {
        // Sets the element at the specified position to false. Adds new rows and columns if needed, filled with false. This method should call the BooleanMatrix.put(int row, int col, boolean value) method.
        put(row, col, false);
    }

    public void put(int row, int col, boolean value) {
        // Stores the element at the specified position to the specified value. Adds new rows and columns if needed, filled with false.
        
        // Expand rows if needed
        while (row >= matrix.size()) {
            matrix.add(new ArrayList<>());
        }
        
        // Expand columns if needed
        for (ArrayList<Boolean> rowList : matrix) {
            while (col >= rowList.size()) {
                rowList.add(false);
            }
        }
        matrix.get(row).set(col, value);
    }

    public void toggle(int row, int col) {
        // Changes the element at the specified position. If the current value is true it is changed to false. If the current value is false it is changed to true.
        boolean currentValue = get(row, col);
        put(row, col, !currentValue);
    }

    public void setAll() {
        // Sets all elements to true. This method should call the BooleanMatrix.putAll(boolean value) method.
        putAll(true);
    }

    public void clearAll() {
        // Clears all elements to false. This method should call the BooleanMatrix.putAll(boolean value) method.
        putAll(false);
    }

    public void putAll(boolean value) {
        // Sets all elements to the specified value.
        for (int i = 0; i < matrix.size(); i++) {
            for (int j = 0; j < matrix.get(0).size(); j++) {
                matrix.get(i).set(j, value);
            }
        }
    }

    public boolean get(int row, int col) {
        // Returns the element at the specified position.
        return matrix.get(row).get(col);
    }

    public int[][] getTruePositions() {
        // Returns the indices of the elements whose value is true. The indices are returned in a P x 2 array of integers, where P is the number of elements with a value of true. Each row in the returned array contains the row and column index of an element with a value of true. The returned array is sorted in increasing order by row and column. This method should call the BooleanMatrix.getPositions(boolean value) method.
        return getPositions(true);
    }

    public int[][] getFalsePositions() {
        // Returns the indices of the elements whose value is false. The indices are returned in a P x 2 array of integers, where P is the number of elements with a value of false. Each row in the returned array contains the row and column index of an element with a value of false. The returned array is sorted in increasing order by row and column. This method should call the BooleanMatrix.getPositions(boolean value) method.
        return getPositions(false);
    }

    public int[][] getPositions(boolean value) {
        // Returns the indices of the elements whose value matches the parameter. The indices are returned in a P x 2 array of integers, where P is the number of elements whose value matches the parameter. Each row in the returned array contains the row and column index of an element whose value matches the parameter. The returned array is sorted in increasing order by row and column. This method should call the BooleanMatrix.getPositions(boolean value) method.
        ArrayList<int[]> positions = new ArrayList<>();
    
        for (int i = 0; i < matrix.size(); i++) {
            for (int j = 0; j < matrix.get(0).size(); j++) {
                if (matrix.get(i).get(j) == value) {
                    positions.add(new int[]{i, j});
                }
            }
        }
        
        int[][] result = new int[positions.size()][2];
        for (int i = 0; i < positions.size(); i++) {
            result[i] = positions.get(i);
        }
        return result;
    }

    public int getNumberTrueValues() {
        // Returns the number of elements whose value is true.
        return getNumberValues(true);
    }

    public int getNumberFalseValues() {
        // Returns the number of elements whose value is false.
        return getNumberValues(false);
    }

    public int getNumberValues(boolean value) {
        // Returns the number of elements with the specified value.
        int count = 0;
        for (ArrayList<Boolean> row : matrix) {
            for (Boolean element : row) {
                if (element == value) {
                    count++;
                }
            }
        }
        return count;
    }

    public String toString() {
        // Returns a string showing: 1) the number of rows, 2) the number of columns, 3) the number of true values, and 4) the number of false values.
        return String.format("numOfRow: %d, numOfCol: %d, True: %d, False: %d", getNumberRows(), getNumberCols(), getNumberTrueValues(), getNumberFalseValues());
    }
}
