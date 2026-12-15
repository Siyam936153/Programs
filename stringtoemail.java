import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    String arr[]={"John Smith","Antony Peter","Paul Samuel"};
	    String domain="company.org";
	    for(int i=0;i<arr.length;i++){
	        String email=arr[i].toLowerCase().replace(" ",".")+domain;
		System.out.println(email);
	    }
	}
}
