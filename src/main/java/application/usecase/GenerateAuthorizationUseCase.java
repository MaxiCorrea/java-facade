package application.usecase;

import java.math.BigDecimal;
import java.util.UUID;

import domain.model.Authorization;

public class GenerateAuthorizationUseCase {

	public Authorization execute(
			final String affiliateId, 
			final BigDecimal copay) {
		return new Authorization(UUID.randomUUID().toString(), affiliateId, copay);
	}

}
