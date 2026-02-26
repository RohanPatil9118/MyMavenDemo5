package String;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="qwertyytrewq";
		int flag=1;
		for(int i=0,j=str.length()-1;i<j;i++,j--)
		{
			if(str.charAt(i)!=str.charAt(j))
			{
				flag=0;
				break;
			}
		}

		if(flag==1)
		{
			System.out.println("pal");
		}
		else
		{
			System.out.println("not");
		}
	}

}
