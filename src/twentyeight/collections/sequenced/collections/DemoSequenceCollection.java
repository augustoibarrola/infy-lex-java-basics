package twentyeight.collections.sequenced.collections;

import java.util.ArrayList;
import java.util.List;

public class DemoSequenceCollection {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>();
		

		list.addFirst("First");
		list.addLast("Last");
		
		System.out.println(list.reversed());
		
	}
}
