package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-recuperarcontrasea")
@JsModule("./views/vista-recuperarcontrasea.ts")
public class VistaRecuperarcontrasea extends LitTemplate {

    @Id("recuperarContrasenaL")
	private H1 recuperarContrasenaL;
	@Id("correoRecuperarContTF")
	private TextField correoRecuperarContTF;
	@Id("haciaAtrasB_Recuperarcontrasea")
	private Button haciaAtrasB_Recuperarcontrasea;
	@Id("siguienteRecuperarContB")
	private Button siguienteRecuperarContB;
	@Id("introducirNuevaContrasenaLayout")
	private Element introducirNuevaContrasenaLayout;

	public VistaRecuperarcontrasea() {
        // You can initialise any data required for the connected UI components here.
    }

	public H1 getRecuperarContrasenaL() {
		return recuperarContrasenaL;
	}

	public void setRecuperarContrasenaL(H1 recuperarContrasenaL) {
		this.recuperarContrasenaL = recuperarContrasenaL;
	}

	public TextField getCorreoRecuperarContTF() {
		return correoRecuperarContTF;
	}

	public void setCorreoRecuperarContTF(TextField correoRecuperarContTF) {
		this.correoRecuperarContTF = correoRecuperarContTF;
	}

	public Button getHaciaAtrasB_Recuperarcontrasea() {
		return haciaAtrasB_Recuperarcontrasea;
	}

	public void setHaciaAtrasB_Recuperarcontrasea(Button haciaAtrasB_Recuperarcontrasea) {
		this.haciaAtrasB_Recuperarcontrasea = haciaAtrasB_Recuperarcontrasea;
	}

	public Button getSiguienteRecuperarContB() {
		return siguienteRecuperarContB;
	}

	public void setSiguienteRecuperarContB(Button siguienteRecuperarContB) {
		this.siguienteRecuperarContB = siguienteRecuperarContB;
	}

	public Element getIntroducirNuevaContrasenaLayout() {
		return introducirNuevaContrasenaLayout;
	}

	public void setIntroducirNuevaContrasenaLayout(Element introducirNuevaContrasenaLayout) {
		this.introducirNuevaContrasenaLayout = introducirNuevaContrasenaLayout;
	}
	
	

}