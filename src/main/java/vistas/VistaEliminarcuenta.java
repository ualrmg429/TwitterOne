package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-eliminarcuenta")
@JsModule("./views/vista-eliminarcuenta.ts")
public class VistaEliminarcuenta extends LitTemplate {

    @Id("nick")
	private Label nick;
	@Id("nombreUsuario")
	private Label nombreUsuario;
	@Id("mensajeIntroducir")
	private Label mensajeIntroducir;
	@Id("contrasena")
	private Label contrasena;
	@Id("contrasenaTF")
	private TextField contrasenaTF;
	@Id("cancelar")
	private Button cancelar;
	@Id("eliminarCuenta")
	private Button eliminarCuenta;
	@Id("fotoPerfil")
	private Element fotoPerfil;

	public VistaEliminarcuenta() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getFotoPerfil() {
		return fotoPerfil;
	}

	public void setFotoPerfil(Element fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}

	public Label getNick() {
		return nick;
	}

	public void setNick(Label nick) {
		this.nick = nick;
	}

	public Label getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(Label nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public Label getMensajeIntroducir() {
		return mensajeIntroducir;
	}

	public void setMensajeIntroducir(Label mensajeIntroducir) {
		this.mensajeIntroducir = mensajeIntroducir;
	}

	public Label getContrasena() {
		return contrasena;
	}

	public void setContrasena(Label contrasena) {
		this.contrasena = contrasena;
	}

	public TextField getContrasenaTF() {
		return contrasenaTF;
	}

	public void setContrasenaTF(TextField contrasenaTF) {
		this.contrasenaTF = contrasenaTF;
	}

	public Button getCancelar() {
		return cancelar;
	}

	public void setCancelar(Button cancelar) {
		this.cancelar = cancelar;
	}

	public Button getEliminarCuenta() {
		return eliminarCuenta;
	}

	public void setEliminarCuenta(Button eliminarCuenta) {
		this.eliminarCuenta = eliminarCuenta;
	}
	

}