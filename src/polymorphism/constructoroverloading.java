package polymorphism;

public class constructoroverloading {

	
		double width,length,height;
		
		constructoroverloading()
		{
			width=0;
			height=0;
			length=0;
			
		}
		
		constructoroverloading(double a, double b, double c)
		{
			width=a;
			length=b;
			height=c;
		}
		
		constructoroverloading(double len)
		{
			width=len;
			length=len;
			height=len;
		}
		
		double boxvolume()
		{
			return(width*length*height);
		}
}

