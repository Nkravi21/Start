package String;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCount {

	public static void main(String[] args) {

		String s="My name is Bhole my name";
		String s1=s.replaceAll(" ", "").toLowerCase();
		LinkedHashMap<Character,Integer>has=new LinkedHashMap<>();
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			has.put(ch,has.getOrDefault(ch,0)+1);
		}
		for(Map.Entry<Character, Integer>map:has.entrySet()) {
			if(map.getValue()>1) {
				System.out.println(map.getKey()+"is"+map.getValue()+"times");
			}
		}

	}

}
/*public static void main(String[] args) 
    {
        String s="I am an Indian I am";
        char[] s1=s.replace(" ","").toCharArray();
        int n=s1.length;
       
        for(int i=0;i<n;i++)
        {
         int count=1;
            for(int j=i+1;j<n;j++)
            {
            if(s1[i]==s1[j])
            {
                count++;
                s1[j]=s1[n-1];
                j--;
                n--;
            } 
            }
            System.out.println(s1[i]+" "+count);
        }
 */
