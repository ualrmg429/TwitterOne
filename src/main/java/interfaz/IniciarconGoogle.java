package interfaz;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.server.VaadinSession;

import basededatos.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.vaadin.twitterone.AppConstants;

import vistas.VistaIniciarcongoogle;
import basededatos.iUsuarioregistrado;
import basededatos.BDPrincipal;
import basededatos.BD_Usuarios;

public class IniciarconGoogle extends VistaIniciarcongoogle {
    public Usuarionoregistrado _usuarionoregistrado;
    private iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
    private APIdeGoogle apiGoogle = new APIdeGoogle(); // Nueva instancia

    public IniciarconGoogle(Usuarionoregistrado _usuarionoregistrado) {
        this._usuarionoregistrado = _usuarionoregistrado;
        
        System.out.println("IniciarconGoogle creado");
    }
    
    public String Procesarinicio() {
        return this.apiGoogle.Procesarinicio();
    }

    // NUEVO método público que debes llamar después de añadir el componente a la UI
    public void procesarInicioGoogle(String correo) {
        UI ui = UI.getCurrent();
        if (ui == null) {
            System.out.println("UI no disponible aún");
            return;
        }
        ui.access(() -> {
//            String correo = Procesarinicio();
            System.out.println(correo);
            if (correo != null) {
                Usuario usuario = (Usuario) this._usuarionoregistrado._iNologueado.login(correo, "GOOGLE_LOGIN");

                if (usuario == null) {
                    String imagenPorDefecto = AppConstants.fPerfil;
                    String imagenFondo = AppConstants.fFondo;
                    
                    System.out.println("Intentando registrar usuario con correo: " + correo);
                    usuario = this._usuarionoregistrado._iNologueado.registrar(
                        "",
                        "",
                        imagenPorDefecto,
                        imagenFondo,
                        correo,
                        "GOOGLE_LOGIN",
                        "GOOGLE_LOGIN",
                        ""
                    );
                    
                    if (usuario == null) {
                        System.err.println("Registro fallido. Usuario es null.");
                    } else {
                        System.out.println("Registro exitoso: " + usuario.getNombre_usuario());
                    }
                }

                VaadinSession.getCurrent().getSession().setAttribute("usuario", usuario);
                UI.getCurrent().navigate("usuarioregistrado");
                
                
//                _usuarionoregistrado.MainView.removeAll();
//                _usuarionoregistrado.MainView.add(new Usuarioregistrado(_usuarionoregistrado.MainView, usuario));
            } else {
                _usuarionoregistrado.MainView.removeAll();
                _usuarionoregistrado.MainView.add(this._usuarionoregistrado);
                Notification.show("No se pudo encontrar un correo válido");
            }
        });
    }
}
