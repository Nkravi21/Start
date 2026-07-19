import java.util.*;
public class CheckRotableStringFromUser {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter the 1st string:");
        String s1=sc.nextLine();
        System.out.print("Enter the 2nd String:");
        String s2=sc.nextLine();
        if(s1.length()!=s2.length()){
            System.out.print("s2 is not rotable");
        }else{
            String temp=s1+s1;
            if(temp.contains(s2)){
                System.out.print("s2 is rotable");
            }else{
                System.out.print("s2 is  not rotable");
            }
            
        }

	}

}
