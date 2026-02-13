package org.vaadin.twitterone;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

import basededatos.Usuario;
import basededatos.iUsuarioregistrado;
import basededatos.BDPrincipal;
import interfaz.Usuarioregistrado;
import basededatos.iNologueado;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;


@Route("usuarioregistrado")
public class RutaUsuarioregistrado extends VerticalLayout {

    private iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
    private iNologueado _iNologueado = new BDPrincipal();

    public RutaUsuarioregistrado() {
        // Obtén la autenticación actual
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || !(authentication.getPrincipal() instanceof OAuth2User)) {
            // No está autenticado, redirige al inicio
            getUI().ifPresent(ui -> ui.navigate(""));
            return;
        }

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();
        Object emailObj = oauthUser.getAttributes().get("email");
        String email = (emailObj != null) ? emailObj.toString() : null;

        if (email == null || email.isEmpty()) {
            getUI().ifPresent(ui -> ui.navigate(""));
            return;
        }

        // Intenta loguear usuario en base de datos
        Usuario usuario = (Usuario) _iNologueado.login(email, "GOOGLE_LOGIN");

        if (usuario == null) {
            // Usuario no existe, lo registramos con datos por defecto
            String imagenPorDefecto = "https://img.freepik.com/vector-premium/icono-perfil-avatar-predeterminado-imagen-usuario-redes-sociales-icono-avatar-gris-silueta-perfil-blanco-ilustracion-vectorial_561158-3407.jpg";
            String imagenFondo = "https://wallpapers.com/images/hd/blank-white-landscape-7sn5o1woonmklx1h.jpg";

            usuario = _iNologueado.registrar(
                "", // nombre
                "", // apellido o lo que uses
                imagenPorDefecto,
                imagenFondo,
                email,
                "GOOGLE_LOGIN",
                "GOOGLE_LOGIN",
                ""
            );
        }

        if (usuario == null) {
            // Registro fallido, redirige al inicio
            getUI().ifPresent(ui -> ui.navigate(""));
            return;
        }

        // Guarda el usuario en sesión para que esté accesible en toda la app
        VaadinSession.getCurrent().getSession().setAttribute("usuario", usuario);

        // Crea la vista principal de usuario registrado y añádela
        MainView main = new MainView(null); // O el main que uses
        Usuarioregistrado vista = new Usuarioregistrado(main, usuario);
        add(vista);
    }
}

