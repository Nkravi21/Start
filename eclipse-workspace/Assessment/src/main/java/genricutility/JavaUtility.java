package genricutility;

import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
	Random rand = new Random();
	int rannum = rand.nextInt(5000);
	return rannum;
	}

}
