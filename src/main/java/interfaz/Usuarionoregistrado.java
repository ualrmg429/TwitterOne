package interfaz;

import org.vaadin.twitterone.MainView;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinSession;
import com.github.fge.jsonschema.main.cli.Main;
// import basededatos.iUsuarionoregistrado;
// import DCL_GUI.IniciarconGoogle;


public class Usuarionoregistrado extends Nologueado {
	/*
	private event _iniciarcomoinvitado;
	private Label _presentacionL;
	private Label _uneteL;
	private Button _crearCuentaB;
	private Button _iniciarSesionB_UsuarioNoRegistrado;
	private Button _iniciarGoogleB_UsuarioNoRegistrado;
	private Imagen _iconoI_UsuarioNoRegistrado;
	public iUsuarionoregistrado _iUsuarionoregistrado;
	*/
	
	public IniciarconGoogle _iniciarconGoogle;
	
	public Usuarionoregistrado(MainView MainView) {
		super(MainView);
		this.getPresentacionInvitadoLayout().setVisible(false);
		this.getPanelIzquierdoInvitado().setVisible(false);
		this.getIniciarInvitadoB().addClickListener(event -> Iniciarcomoinvitado());
		this.getIniciarGoogleB_UsuarioNoRegistrado().addClickListener(event -> IniciarconGoogle());

	}

	public void Iniciarcomoinvitado() {
		MainView.removeAll();
		MainView.add(new Invitado(MainView));
	}
//
//	public void IniciarconGoogle() {
//		this._iniciarconGoogle = new IniciarconGoogle(this);
//		MainView.removeAll();
//		MainView.add(this._iniciarconGoogle);
//	
//	}
	
	public void IniciarconGoogle() {
	    UI.getCurrent().getPage().setLocation("/oauth2/authorization/google");
	}
}