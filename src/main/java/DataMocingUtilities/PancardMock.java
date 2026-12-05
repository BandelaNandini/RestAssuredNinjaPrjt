package DataMocingUtilities;

import org.mockito.Mockito;

public class PancardMock {

	public String isvalid(String pncard) {

		if (pncard.matches("[A-Z]{5}[0-9]{4}[A-Z]") == true) {
			return "is valid pancard";
		} else {
			return "is invalid pan";
		}
	}

	public static PancardMock getMockObject()
	{
		PancardMock mocobj = Mockito.mock(PancardMock.class);
		
		Mockito.when(mocobj.isvalid("ABCDE1234A"))
				.thenReturn("Valid Pan Card");
		Mockito.when(mocobj.isvalid("ABCDE1234B"))
		.thenReturn("Valid Pan Card");
		Mockito.when(mocobj.isvalid("AGHk8uo0jh"))
		.thenReturn("InValid Pan Card");
		
		return mocobj;
	}
}
