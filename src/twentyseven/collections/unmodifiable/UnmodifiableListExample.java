package twentyseven.collections.unmodifiable;

import java.util.List;

public class UnmodifiableListExample {

	public static void main(String[] args) {

		List<String> configList = List.of("Settings1", "Settings2");
		
		try {
			configList.add("Settings3");
		} catch (UnsupportedOperationException e) {
			System.out.println("Cannot modify unmodifiable collection!!");
		}

	}

}
