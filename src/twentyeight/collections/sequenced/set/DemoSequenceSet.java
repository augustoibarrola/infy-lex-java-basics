package twentyeight.collections.sequenced.set;

import java.util.LinkedHashSet;

public class DemoSequenceSet {

	public static void main(String[] args) {

		LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
		linkedHashSet.addFirst("First");
		linkedHashSet.addFirst("First");
		linkedHashSet.addLast("Last");
		
		System.out.println(linkedHashSet.reversed());
	}

}
