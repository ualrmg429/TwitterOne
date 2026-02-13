package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.PasswordField;

@Tag("vista-introducircodigoconfirmacion")
@JsModule("./views/vista-introducircodigoconfirmacion.ts")
public class VistaIntroducircodigoconfirmacion extends LitTemplate {

    @Id("introducirNuevacontrasenaLayout")
	private Element introducirNuevacontrasenaLayout;
	@Id("introduzcaContrasenia")
	private H1 introduzcaContrasenia;
	@Id("codigoContraseniaTF")
	private TextField codigoContraseniaTF;
	@Id("siguienteNuevaContraseniaB")
	private Button siguienteNuevaContraseniaB;
	@Id("verificarIdentidadLayout")
	private HorizontalLayout verificarIdentidadLayout;
	@Id("avisoEnvioCodL")
	private Label avisoEnvioCodL;
	@Id("introduzcaCodL")
	private Label introduzcaCodL;
	@Id("codigoIdentidadTF")
	private TextField codigoIdentidadTF;
	@Id("reenviarCodigoB")
	private Button reenviarCodigoB;
	@Id("verificarRegistroB")
	private Button verificarRegistroB;
	@Id("haciaAtrasB")
	private Button haciaAtrasB;
	@Id("nuevaContraseniaTF")
	private PasswordField nuevaContraseniaTF;

	public VistaIntroducircodigoconfirmacion() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getIntroducirNuevacontrasenaLayout() {
		return introducirNuevacontrasenaLayout;
	}

	public void setIntroducirNuevacontrasenaLayout(Element introducirNuevacontrasenaLayout) {
		this.introducirNuevacontrasenaLayout = introducirNuevacontrasenaLayout;
	}

	public H1 getIntroduzcaContrasenia() {
		return introduzcaContrasenia;
	}

	public void setIntroduzcaContrasenia(H1 introduzcaContrasenia) {
		this.introduzcaContrasenia = introduzcaContrasenia;
	}

	public TextField getCodigoContraseniaTF() {
		return codigoContraseniaTF;
	}

	public void setCodigoContraseniaTF(TextField codigoContraseniaTF) {
		this.codigoContraseniaTF = codigoContraseniaTF;
	}

	public PasswordField getNuevaContraseniaTF() {
		return nuevaContraseniaTF;
	}

	public void setNuevaContraseniaTF(PasswordField nuevaContraseniaTF) {
		this.nuevaContraseniaTF = nuevaContraseniaTF;
	}

	public Button getSiguienteNuevaContraseniaB() {
		return siguienteNuevaContraseniaB;
	}

	public void setSiguienteNuevaContraseniaB(Button siguienteNuevaContraseniaB) {
		this.siguienteNuevaContraseniaB = siguienteNuevaContraseniaB;
	}

	public HorizontalLayout getVerificarIdentidadLayout() {
		return verificarIdentidadLayout;
	}

	public void setVerificarIdentidadLayout(HorizontalLayout verificarIdentidadLayout) {
		this.verificarIdentidadLayout = verificarIdentidadLayout;
	}

	public Label getAvisoEnvioCodL() {
		return avisoEnvioCodL;
	}

	public void setAvisoEnvioCodL(Label avisoEnvioCodL) {
		this.avisoEnvioCodL = avisoEnvioCodL;
	}

	public Label getIntroduzcaCodL() {
		return introduzcaCodL;
	}

	public void setIntroduzcaCodL(Label introduzcaCodL) {
		this.introduzcaCodL = introduzcaCodL;
	}

	public TextField getCodigoIdentidadTF() {
		return codigoIdentidadTF;
	}

	public void setCodigoIdentidadTF(TextField codigoIdentidadTF) {
		this.codigoIdentidadTF = codigoIdentidadTF;
	}

	public Button getReenviarCodigoB() {
		return reenviarCodigoB;
	}

	public void setReenviarCodigoB(Button reenviarCodigoB) {
		this.reenviarCodigoB = reenviarCodigoB;
	}

	public Button getVerificarRegistroB() {
		return verificarRegistroB;
	}

	public void setVerificarRegistroB(Button verificarRegistroB) {
		this.verificarRegistroB = verificarRegistroB;
	}

	public Button getHaciaAtrasB() {
		return haciaAtrasB;
	}

	public void setHaciaAtrasB(Button haciaAtrasB) {
		this.haciaAtrasB = haciaAtrasB;
	}
	
	

}