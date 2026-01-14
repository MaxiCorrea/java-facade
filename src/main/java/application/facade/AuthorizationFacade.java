package application.facade;

import java.math.BigDecimal;

import application.usecase.GenerateAuthorizationUseCase;
import application.usecase.ValidateAffiliateUseCase;
import application.usecase.ValidateCoverageUseCase;
import domain.model.Authorization;

public class AuthorizationFacade {

	private final GenerateAuthorizationUseCase authorizationUseCase;
	private final ValidateAffiliateUseCase affiliateUseCase;
	private final ValidateCoverageUseCase coverageUseCase;
	
	public AuthorizationFacade(
			final GenerateAuthorizationUseCase authorizationUseCase,
			final ValidateAffiliateUseCase affiliateUseCase,
			final ValidateCoverageUseCase coverageUseCase) {
		this.authorizationUseCase = authorizationUseCase;
		this.affiliateUseCase = affiliateUseCase;
		this.coverageUseCase = coverageUseCase;
	}
	
	public Authorization authorize(
			final String affiliatedId,
			final String coverageCode) {
		affiliateUseCase.execute(affiliatedId);
		BigDecimal copay = coverageUseCase.execute(coverageCode);
		Authorization authorization = authorizationUseCase.execute(affiliatedId, copay);
		return authorization;
	}
	
}
