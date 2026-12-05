package UsingDataMockingUtilities;

import org.testng.Assert;

import DataMocingUtilities.Pancard;

public class PancardValidation {
	
	public static void main(String[] args) {
		
		Pancard obj = Pancard.getMockObject();
		System.out.println(obj.isvalid("ABCDE1234A"));
		System.out.println(obj.isvalid("AGHk8uo0jh"));
		
		Assert.assertEquals(obj.isvalid("ABCDE1234A"), "Valid Pan Card");
	}

}
