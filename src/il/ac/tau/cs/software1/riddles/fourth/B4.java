package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String> {

	private String[] strings;
	private int k;
	private int current = 0;         

	public B4(String[] strings, int k) {
		this.strings = strings;
		this.k = k;
	}

	@Override
	public boolean hasNext() {
		return current < (strings.length*k);       
	}

	@Override
	public String next() {
		String result = strings[current%strings.length];
		current++;
		return result;
	}
}