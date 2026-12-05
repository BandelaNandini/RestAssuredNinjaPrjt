package UsingDataMockingUtilities;

import org.testng.Assert;

import DataMocingUtilities.PancardMock;

public class PancardValidation {

	public static void main(String[] args) {

		PancardMock obj = PancardMock.getMockObject();
		System.out.println(obj.isvalid("ABCDE1234A"));
		System.out.println(obj.isvalid("AGHk8uo0jh"));

		Assert.assertEquals(obj.isvalid("ABCDE1234A"), "Valid Pan Card");
	}

}
