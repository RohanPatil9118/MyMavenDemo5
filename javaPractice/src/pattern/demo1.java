package pattern;

public class demo1 {

	public static void main(String[] args) {
		
		int n=4;
		for(int i=1;i<=n;i++,System.out.println())
		{
			for(int j=1;j<=i;j++)
			{
				if(i%2==0)
				{
					if(j%2==1)
						System.out.print("- ");
					else
						System.out.print("* ");
				}
				else
				{
					if(j%2==1)
						System.out.print("* ");
					else
						System.out.print("- ");
				}
			}
		}

	}

}
