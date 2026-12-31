package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {

	@Override
	public String foo() {
		String s = new C1().foo();       // call foo() of a C1 object
		return s.substring(0, s.length()-1);           // s without its last character
	}
}
