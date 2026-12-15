import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    StringBuilder sb=new StringBuilder(String.valueOf(n));
	    for(int i=0;i<sb.length();i++){
	        if(sb.charAt(i)=='6'){
	            sb.setCharAt(i,'9');
	            break;
	        }
	    }
	        int num=Integer.parseInt(sb.toString());
	        System.out.println(num);
	}
}
