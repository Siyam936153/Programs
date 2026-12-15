import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    StringBuilder sb=new StringBuilder();
	    while(n>9){
	        sb.append("9");
	        n-=9;
	    }
	    if(n>0){
	        sb.insert(0,n);
	    }
	    System.out.println(sb);
	}
}
