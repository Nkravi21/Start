package Collection;

import java.util.ArrayList;
import java.util.List;

public class PrimenumberUsingList {

	public static void main(String[] args) {
		List<Integer> primes = new ArrayList<>();
		int range = 50;
		for (int num = 2; num <= range; num++) {
			if (isprime(num))
				primes.add(num);
		}

		System.out.println(primes); // Moved inside main
	}

	public static boolean isprime(int num) {
		if (num < 2)
			return false;
		for (int i = 2; i <= Math.sqrt(num); i++) {
			if (num % i == 0)
				return false;
		
	 }
		return true;

}
}