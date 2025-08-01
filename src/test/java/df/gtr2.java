package df;

import java.util.HashMap;
import java.util.Map;

public class gtr2 {
	public static void main(String[] args) {
		String s ="harishkumar elangovan";
		String[] sr = s.split(" ");
		String j = sr[0] + sr[1];
		Map<Character,Integer> maps = new HashMap<Character, Integer>();
		for(char ch : j.toCharArray()) {
			if(maps.containsKey(ch)) {
				maps.put(ch, maps.get(ch)+1);
			}
			else {
				maps.put(ch, 1);
			}
		}
		System.out.println(maps);
	}
	

}
