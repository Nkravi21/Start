package String;

public class ReplaceString {

	public static void main(String[] args) {
		String s="My name is Ravi";
		
		String[]s1=s.split(" ");
		for(int i=0;i<s1.length;i++) {
			if(i==2) {
				System.out.print("Singh");
			}else {
				System.out.print(s1[i]);
			}
			System.out.print(" ");
			
		}

	}

}
/*package String;

public class ReplaceString {

    public static void main(String[] args) {

        String s = "My name is Ravi";
        String[] s1 = s.split(" ");

        for(int i = 0; i < s1.length; i++) {

            System.out.print(s1[i] + " ");

            if(i == 2) {
                System.out.print("Singh ");
            }
        }
    }
}*/