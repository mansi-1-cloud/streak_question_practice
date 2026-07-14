import java.util.*;

public class SequentialDigits {
    public static List<Integer> sequentialDigits(int low, int high) {
        List<Integer> result = new ArrayList<>();
        String digits = "123456789";
        for (int len = 2; len <= 9; len++) {
            for (int start = 0; start + len <= 9; start++) {
                int num = Integer.parseInt(digits.substring(start, start + len));
                if (num >= low && num <= high) {
                    result.add(num);
                }
            }
        }

        Collections.sort(result); 
        return result;
    }

    public static void main(String[] args) {
        int low = 100, high = 300;
        System.out.println(sequentialDigits(low, high)); 
    }
}


/*Think of it like this:

Numbers with sequential digits are just little "slices" taken out of the string "123456789".
For example:

Slice "123" → number 123

Slice "234" → number 234

Slice "4567" → number 4567

So the intuition is:

Sequential digits are fixed patterns — they always come from consecutive digits in order.

Instead of checking every number between low and high, we only need to look at these slices of "123456789".

Then we just pick the ones that fall inside the given range.

This makes the problem much simpler:

You don’t generate random numbers.

You don’t need heavy math.

You just cut pieces out of "123456789" and check if they fit.

👉 In your example [100, 300], the slices "123" and "234" are the only ones that land in that range, so the answer is [123, 234].

It’s basically like sliding a window across "123456789" and collecting the numbers that match your range.

Would you like me to also show you a visual sliding window diagram of "123456789" so you can literally see how 123 and 234 are picked?*/