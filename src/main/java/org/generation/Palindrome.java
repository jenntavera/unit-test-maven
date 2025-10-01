package org.generation;

public class Palindrome {
	
	public boolean isPalindrome(String text) {
		String normalizedText = text.replaceAll("\\s", "").toLowerCase();
		
		int left = 0;
		int right = normalizedText.length() - 1;
		
		while(left < right) {
			if(normalizedText.charAt(left) != normalizedText.charAt(right)) {
				return false;
			}
			
			left++;
			right--;
		}
		return true;
	}
}


