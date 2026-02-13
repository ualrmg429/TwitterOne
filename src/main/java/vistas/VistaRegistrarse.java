package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;

@Tag("vista-registrarse")
@JsModule("./views/vista-registrarse.ts")
public class VistaRegistrarse extends LitTemplate {

    @Id("crearCuentaTituloL")
	private H1 crearCuentaTituloL;
	@Id("nickRegistrarseTF")
	private TextField nickRegistrarseTF;
	@Id("correoRegistrarseTF")
	private TextField correoRegistrarseTF;
	@Id("descripcionRegistrarseTF")
	private TextArea descripcionRegistrarseTF;
	@Id("nombreUsuarioRegistrarse")
	private TextField nombreUsuarioRegistrarse;
	@Id("imagenPerfilRegistrarseTF")
	private TextField imagenPerfilRegistrarseTF;
	@Id("imagenFondoRegistrarseTF")
	private TextField imagenFondoRegistrarseTF;
	@Id("haciaAtrasB_Registrarse")
	private Button haciaAtrasB_Registrarse;
	@Id("siguienteRegistrarseB")
	private Button siguienteRegistrarseB;
	@Id("verificarIdentidadLayout")
	private HorizontalLayout verificarIdentidadLayout;
	@Id("contrasenaRegistrarseTF")
	private PasswordField contrasenaRegistrarseTF;
	@Id("repContrasenaRegistrarseTF")
	private PasswordField repContrasenaRegistrarseTF;

	public VistaRegistrarse() {
        // You can initialise any data required for the connected UI components here.
    }

	public H1 getCrearCuentaTituloL() {
		return crearCuentaTituloL;
	}

	public void setCrearCuentaTituloL(H1 crearCuentaTituloL) {
		this.crearCuentaTituloL = crearCuentaTituloL;
	}

	public TextField getNickRegistrarseTF() {
		return nickRegistrarseTF;
	}

	public void setNickRegistrarseTF(TextField nickRegistrarseTF) {
		this.nickRegistrarseTF = nickRegistrarseTF;
	}

	public TextField getCorreoRegistrarseTF() {
		return correoRegistrarseTF;
	}

	public void setCorreoRegistrarseTF(TextField correoRegistrarseTF) {
		this.correoRegistrarseTF = correoRegistrarseTF;
	}

	public TextArea getDescripcionRegistrarseTF() {
		return descripcionRegistrarseTF;
	}

	public void setDescripcionRegistrarseTF(TextArea descripcionRegistrarseTF) {
		this.descripcionRegistrarseTF = descripcionRegistrarseTF;
	}

	public TextField getNombreUsuarioRegistrarse() {
		return nombreUsuarioRegistrarse;
	}

	public void setNombreUsuarioRegistrarse(TextField nombreUsuarioRegistrarse) {
		this.nombreUsuarioRegistrarse = nombreUsuarioRegistrarse;
	}

	public TextField getImagenPerfilRegistrarseTF() {
		return imagenPerfilRegistrarseTF;
	}

	public void setImagenPerfilRegistrarseTF(TextField imagenPerfilRegistrarseTF) {
		this.imagenPerfilRegistrarseTF = imagenPerfilRegistrarseTF;
	}

	public TextField getImagenFondoRegistrarseTF() {
		return imagenFondoRegistrarseTF;
	}

	public void setImagenFondoRegistrarseTF(TextField imagenFondoRegistrarseTF) {
		this.imagenFondoRegistrarseTF = imagenFondoRegistrarseTF;
	}

	public PasswordField getContrasenaRegistrarseTF() {
		return contrasenaRegistrarseTF;
	}

	public void setContrasenaRegistrarseTF(PasswordField contrasenaRegistrarseTF) {
		this.contrasenaRegistrarseTF = contrasenaRegistrarseTF;
	}

	public PasswordField getRepContrasenaRegistrarseTF() {
		return repContrasenaRegistrarseTF;
	}

	public void setRepContrasenaRegistrarseTF(PasswordField repContrasenaRegistrarseTF) {
		this.repContrasenaRegistrarseTF = repContrasenaRegistrarseTF;
	}

	public Button getHaciaAtrasB_Registrarse() {
		return haciaAtrasB_Registrarse;
	}

	public void setHaciaAtrasB_Registrarse(Button haciaAtrasB_Registrarse) {
		this.haciaAtrasB_Registrarse = haciaAtrasB_Registrarse;
	}

	public Button getSiguienteRegistrarseB() {
		return siguienteRegistrarseB;
	}

	public void setSiguienteRegistrarseB(Button siguienteRegistrarseB) {
		this.siguienteRegistrarseB = siguienteRegistrarseB;
	}

	public HorizontalLayout getVerificarIdentidadLayout() {
		return verificarIdentidadLayout;
	}

	public void setVerificarIdentidadLayout(HorizontalLayout verificarIdentidadLayout) {
		this.verificarIdentidadLayout = verificarIdentidadLayout;
	}
	
	

}