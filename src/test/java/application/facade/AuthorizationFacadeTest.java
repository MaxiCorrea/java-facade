package application.facade;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import application.usecase.GenerateAuthorizationUseCase;
import application.usecase.ValidateAffiliateUseCase;
import application.usecase.ValidateCoverageUseCase;
import domain.model.Authorization;

class AuthorizationFacadeTest {

	@Test
	void shouldAuthorizeSuccessfully() {
		ValidateAffiliateUseCase validateAffiliateUseCase = Mockito.mock(ValidateAffiliateUseCase.class);
		ValidateCoverageUseCase validateCoverageUseCase = Mockito.mock(ValidateCoverageUseCase.class);
		GenerateAuthorizationUseCase generateAuthorizationUseCase = Mockito.mock(GenerateAuthorizationUseCase.class);
		AuthorizationFacade facade = new AuthorizationFacade(generateAuthorizationUseCase, validateAffiliateUseCase, validateCoverageUseCase);
		Authorization authorizationExpected = new Authorization("AUTH-1", "AFF-1", BigDecimal.ZERO);
		Mockito.when(validateCoverageUseCase.execute("FULL")).thenReturn(BigDecimal.ZERO);
		Mockito.when(generateAuthorizationUseCase.execute("AFF-1", BigDecimal.ZERO)).thenReturn(authorizationExpected);
		Authorization authorizationResult = facade.authorize("AFF-1", "FULL");
		assertEquals(authorizationExpected, authorizationResult);
		Mockito.verify(validateAffiliateUseCase).execute("AFF-1");
		Mockito.verify(validateCoverageUseCase).execute("FULL");
	}

}
