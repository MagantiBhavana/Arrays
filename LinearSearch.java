import java.util.*;
public class LinearSearch {
	public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
	    int n=s.nextInt();
	    int a[]=new int[n];
	    for(int i=0;i<n;i++)
	    a[i]=s.nextInt();
	    System.out.print("Enter the element to be searched: ");
	    int ele=s.nextInt();
	    for(int i=0;i<n;i++)
	    {
	        if(a[i]==ele)
	        System.out.println("Index="+i);
	    }
}
}
