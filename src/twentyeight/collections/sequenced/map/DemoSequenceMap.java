package twentyeight.collections.sequenced.map;

import java.util.LinkedHashMap;

public class DemoSequenceMap {

	public static void main(String[] args) {

		LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
		linkedHashMap.putFirst("First", "1st");
		linkedHashMap.put("Second", "2nd");
		linkedHashMap.putLast("Last", "1st");
		
		System.out.println(linkedHashMap.sequencedEntrySet());
		System.out.println(linkedHashMap.sequencedKeySet());
		System.out.println(linkedHashMap.reversed());
	}

}
