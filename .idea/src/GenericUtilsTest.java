public class GenericUtilsTest{
    public static void main(String[] args){
        String[] words = {"Java", "Generics", "Are", "Useful"};
        GenericUtils.reverse(words);

        System.out.println("Reversed String array:");
        for (String word : words) {
            System.out.print(word + " ");
        }
        System.out.println();

        //integer test
        Integer[] integers = {1, 2, 3, 4, 5};
        double intSum = GenericUtils.sum(integers);
        System.out.println("Sum of integers: " + intSum);

        //double test
        Double[] doubles = {1.5, 2.5, 3.0};
        double doubleSum = GenericUtils.sum(doubles);
        System.out.println("Sum of doubles: " + doubleSum);
    }
}
