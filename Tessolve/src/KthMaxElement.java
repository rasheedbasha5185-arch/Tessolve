import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class KthMaxElement {
    public static void main(String[] args) {
        int[] numbers = {2, 1, 8, 15, 1, 10, 12};
        int k = 2;

        // Using Java 8 Streams
        Optional<Integer> kthMax = Arrays.stream(numbers)
                .boxed() // convert int to Integer
                .distinct() // remove duplicates
                .sorted(Comparator.reverseOrder()) // descending order
                .skip(k - 1) // skip first k-1 elements
                .findFirst(); // get the kth element

        if (kthMax.isPresent()) {
            System.out.println(k + "th maximum element is: " + kthMax.get());
        } else {
            System.out.println("The array does not have " + k + " distinct elements.");
        }
    }
}
