public class GenericUtils {
    /**
     * Reverses the given array in-place.
     * No new array is created.
     * @param <T>   the type of the array elements
     * @param array the array to be reversed
     */
    public static <T> void reverse(T[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }

    /**
     * Calculates the sum of all values in the given array.
     * Only subclasses of Number are allowed.
     * @param <T>   the type of the array elements
     * @param array the array containing numbers
     * @return the sum of all values as double
     */
    public static <T extends Number> double sum(T[] array) {
        double result = 0.0;

        for (T value : array) {
            result += value.doubleValue();
        }

        return result;
    }
}