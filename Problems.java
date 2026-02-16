import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Problems {
    public static int minNumberOfFrogs(String s) {
        String str="croak";
        int i=0,j=0,count=1,strLen=str.length()-1;


        while(i<s.length()-1 && j<=strLen){
           if(s.charAt(i)!=str.charAt(j) && i%strLen!=0){
               j = 0;
               count++;
           }
           System.out.print("\n"+s.charAt(i)+" "+str.charAt(j)+" "+(i%strLen));
           i++;
           j++;
        }
        return count;
    }

    public static String rearrangeWords(String s) {
        s=s.toLowerCase();
        String[] str=s.split(" ");
        String result=new String();
        int j=0;
        System.out.print(Arrays.toString(str)+"\n");
        String tmp;
        for(int i=0;i<str.length-1;i++){
            for(j=0;j<str.length-i-1;j++) {
                if(str[j].length() > str[j+1].length()) {
                    tmp = str[j];
                    str[j] = str[j+1];
                    str[j+1] = tmp;
                }
                result += " ";
            }
            System.out.print(Arrays.toString(str)+"\n");
        }
        result+=str[0].substring(0,1).toUpperCase()+str[0].substring(1)+" ";
        for(int i=1;i<str.length;i++)
            result+=str[i]+" ";
        return result;
    }//On and keep calm carry
}
