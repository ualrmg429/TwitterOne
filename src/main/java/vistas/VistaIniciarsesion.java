package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.textfield.PasswordField;

@Tag("vista-iniciarsesion")
@JsModule("./views/vista-iniciarsesion.ts")
public class VistaIniciarsesion extends LitTemplate {

    @Id("iniciarSesionTituloL")
	private H1 iniciarSesionTituloL;
	@Id("nickInicioSesionTF")
	private TextField nickInicioSesionTF;
	@Id("siguienteB_IniciarSesion")
	private Button siguienteB_IniciarSesion;
	@Id("recuperarContrasenaB")
	private Button recuperarContrasenaB;
	@Id("recuperarContrasenaLayout")
	private Element recuperarContrasenaLayout;
	@Id("haciaAtrasB_IniciaSesion")
	private Button haciaAtrasB_IniciaSesion;
	@Id("contrasenaInicioSesionTF")
	private PasswordField contrasenaInicioSesionTF;

	public VistaIniciarsesion() {
        // You can initialise any data required for the connected UI components here.
    }

	public H1 getIniciarSesionTituloL() {
		return iniciarSesionTituloL;
	}

	public void setIniciarSesionTituloL(H1 iniciarSesionTituloL) {
		this.iniciarSesionTituloL = iniciarSesionTituloL;
	}

	public TextField getNickInicioSesionTF() {
		return nickInicioSesionTF;
	}

	public void setNickInicioSesionTF(TextField nickInicioSesionTF) {
		this.nickInicioSesionTF = nickInicioSesionTF;
	}

	public PasswordField getContrasenaInicioSesionTF() {
		return contrasenaInicioSesionTF;
	}

	public void setContrasenaInicioSesionTF(PasswordField contrasenaInicioSesionTF) {
		this.contrasenaInicioSesionTF = contrasenaInicioSesionTF;
	}

	public Button getSiguienteB_IniciarSesion() {
		return siguienteB_IniciarSesion;
	}

	public void setSiguienteB_IniciarSesion(Button siguienteB_IniciarSesion) {
		this.siguienteB_IniciarSesion = siguienteB_IniciarSesion;
	}

	public Button getRecuperarContrasenaB() {
		return recuperarContrasenaB;
	}

	public void setRecuperarContrasenaB(Button recuperarContrasenaB) {
		this.recuperarContrasenaB = recuperarContrasenaB;
	}

	public Element getRecuperarContrasenaLayout() {
		return recuperarContrasenaLayout;
	}

	public void setRecuperarContrasenaLayout(Element recuperarContrasenaLayout) {
		this.recuperarContrasenaLayout = recuperarContrasenaLayout;
	}

	public Button getHaciaAtrasB_IniciaSesion() {
		return haciaAtrasB_IniciaSesion;
	}

	public void setHaciaAtrasB_IniciaSesion(Button haciaAtrasB_IniciaSesion) {
		this.haciaAtrasB_IniciaSesion = haciaAtrasB_IniciaSesion;
	}
	
	
	

}