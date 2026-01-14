package application.usecase;

public class ValidateAffiliateUseCase {

	public void execute(
			final String affiliateId) {
		if(affiliateId == null || affiliateId.isBlank()) 
			throw new IllegalArgumentException("AffiliateId is invalid");
	}
	
}
