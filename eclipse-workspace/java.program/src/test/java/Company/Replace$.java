package Company;

public class Replace$ {

	public static void main(String[] args) {
		String str= "My name is Maruti"  ;
        String s1=str.toLowerCase();
        int count=0;
        String result="";
        for(int i=0;i<s1.length();i++){
          char ch=s1.charAt(i);
          if(ch=='m'){
              count++;
              if(count==1){
            result+="$";
        }else if(count==2){
            result+="$$";
        }else if(count==3){
           result+="$$$";
        }
        }
        else{
            result+=ch;
          
        }
        }
        System.out.print(result);
       

	}

}
