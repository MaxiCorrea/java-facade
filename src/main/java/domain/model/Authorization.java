package domain.model;

import java.math.BigDecimal;

public class Authorization {

	private final String id;
	private final String affiliateId;
	private final BigDecimal copay;
	
	public Authorization(
			final String id, 
			final String affiliateId, 
			final BigDecimal copay) {
		this.id = id;
		this.affiliateId = affiliateId;
		this.copay = copay;
	}

	public String getId() {
		return id;
	}
	
	public String getAffiliateId() {
		return affiliateId;
	}
	
	public BigDecimal getCopay() {
		return copay;
	}
	
}
