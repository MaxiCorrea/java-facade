package application.usecase;

import java.math.BigDecimal;

public class ValidateCoverageUseCase {

	public BigDecimal execute(
			String coverageCode) {
		if("FULL".equals(coverageCode)) 
			return BigDecimal.ZERO;
		return new BigDecimal("1500");
	}
	
}
