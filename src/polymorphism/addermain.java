package polymorphism;

public class addermain {

	public static void main(String[] args) {
		adder add=new adder();
		add.sum();
		add.sum(50, 25);
		add.sum(100, 30.5);
		add.sum(55.89, 100);

	}

}
