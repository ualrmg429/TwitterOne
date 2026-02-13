package interfaz;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;

// import DCL_GUI.IniciarconGoogle;

public class APIdeGoogle {
	public IniciarconGoogle _iniciarconGoogle;

	public String Procesarinicio() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication != null && authentication.isAuthenticated() && authentication.getPrincipal() instanceof OAuth2User) {
			OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();

			if (!oauthUser.getAttributes().containsKey("email")) {
				System.err.println("El atributo 'email' no está presente en el usuario OAuth.");
				return null;
			}

			Object email = oauthUser.getAttributes().get("email");
			return email != null ? email.toString() : null;
		}

		return null;
	}
}