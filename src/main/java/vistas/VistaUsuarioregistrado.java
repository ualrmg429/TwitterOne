package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-usuarioregistrado")
@JsModule("./views/vista-usuarioregistrado.ts")
public class VistaUsuarioregistrado extends LitTemplate {

    @Id("logoI")
	private Image logoI;
	@Id("verUsuariosB")
	private Button verUsuariosB;
	@Id("muroUsuarioB")
	private Button muroUsuarioB;
	@Id("verHashtagsB")
	private Button verHashtagsB;
	@Id("verNotificacionesB")
	private Button verNotificacionesB;
	@Id("verPerfilB")
	private Button verPerfilB;
	@Id("postearB")
	private Button postearB;
	@Id("cerrarSesionB_Usuario")
	private Button cerrarSesionB_Usuario;
	@Id("panelIzquierdoUsuarioRegistrado")
	private VerticalLayout panelIzquierdoUsuarioRegistrado;
	@Id("otroCasoLayout")
	private Element otroCasoLayout;
	@Id("usuarioL")
	private HorizontalLayout usuarioL;
	@Id("nombreUsuario")
	private Label nombreUsuario;
	@Id("fotoPerfil")
	private Element fotoPerfil;
	public VistaUsuarioregistrado() {
        // You can initialise any data required for the connected UI components here.
    }

	public Image getLogoI() {
		return logoI;
	}

	public void setLogoI(Image logoI) {
		this.logoI = logoI;
	}

	public Button getVerUsuariosB() {
		return verUsuariosB;
	}

	public void setVerUsuariosB(Button verUsuariosB) {
		this.verUsuariosB = verUsuariosB;
	}

	public Button getMuroUsuarioB() {
		return muroUsuarioB;
	}

	public void setMuroUsuarioB(Button muroUsuarioB) {
		this.muroUsuarioB = muroUsuarioB;
	}

	public Button getVerHashtagsB() {
		return verHashtagsB;
	}

	public void setVerHashtagsB(Button verHashtagsB) {
		this.verHashtagsB = verHashtagsB;
	}

	public Button getVerNotificacionesB() {
		return verNotificacionesB;
	}

	public void setVerNotificacionesB(Button verNotificacionesB) {
		this.verNotificacionesB = verNotificacionesB;
	}

	public Button getVerPerfilB() {
		return verPerfilB;
	}

	public void setVerPerfilB(Button verPerfilB) {
		this.verPerfilB = verPerfilB;
	}

	public Button getPostearB() {
		return postearB;
	}

	public void setPostearB(Button postearB) {
		this.postearB = postearB;
	}

	public Button getCerrarSesionB_Usuario() {
		return cerrarSesionB_Usuario;
	}

	public void setCerrarSesionB_Usuario(Button cerrarSesionB_Usuario) {
		this.cerrarSesionB_Usuario = cerrarSesionB_Usuario;
	}


	public VerticalLayout getPanelIzquierdoUsuarioRegistrado() {
		return panelIzquierdoUsuarioRegistrado;
	}

	public void setPanelIzquierdoUsuarioRegistrado(VerticalLayout panelIzquierdoUsuarioRegistrado) {
		this.panelIzquierdoUsuarioRegistrado = panelIzquierdoUsuarioRegistrado;
	}

	public Element getOtroCasoLayout() {
		return otroCasoLayout;
	}

	public void setOtroCasoLayout(Element otroCasoLayout) {
		this.otroCasoLayout = otroCasoLayout;
	}

	public HorizontalLayout getUsuarioL() {
		return usuarioL;
	}

	public void setUsuarioL(HorizontalLayout usuarioL) {
		this.usuarioL = usuarioL;
	}

	public Label getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(Label nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public Element getFotoPerfil() {
		return fotoPerfil;
	}

	public void setFotoPerfil(Element fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}
	
	

}