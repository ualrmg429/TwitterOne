package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.dom.Element;

@Tag("vista-editarperfil")
@JsModule("./views/vista-editarperfil.ts")
public class VistaEditarperfil extends LitTemplate {

    @Id("eliminarCuentaB")
	private Button eliminarCuentaB;
	@Id("nombreL")
	private Label nombreL;
	@Id("usuarioL")
	private Label usuarioL;
	@Id("descripcionL")
	private Label descripcionL;
	@Id("fotoPerfilL")
	private Label fotoPerfilL;
	@Id("fotoFondoL")
	private Label fotoFondoL;
	@Id("nombreTF")
	private TextField nombreTF;
	@Id("usuarioTF")
	private TextField usuarioTF;
	@Id("fotoPerfilTF")
	private TextField fotoPerfilTF;
	@Id("descripcionTA")
	private TextArea descripcionTA;
	@Id("guardarB")
	private Button guardarB;
	@Id("fotoFondoTF")
	private TextField fotoFondoTF;
	@Id("fotoPerfil")
	private Element fotoPerfil;
	@Id("fotoFondoI")
	private Element fotoFondoI;
	@Id("cancelarGuardado")
	private Button cancelarGuardado;

	public VistaEditarperfil() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getFotoFondoI() {
		return fotoFondoI;
	}

	public void setFotoFondoI(Element fotoFondoI) {
		this.fotoFondoI = fotoFondoI;
	}

	public Element getFotoPerfil() {
		return fotoPerfil;
	}

	public void setFotoPerfil(Element fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}

	public Button getEliminarCuentaB() {
		return eliminarCuentaB;
	}

	public void setEliminarCuentaB(Button eliminarCuentaB) {
		this.eliminarCuentaB = eliminarCuentaB;
	}

	public Label getNombreL() {
		return nombreL;
	}

	public void setNombreL(Label nombreL) {
		this.nombreL = nombreL;
	}

	public Label getUsuarioL() {
		return usuarioL;
	}

	public void setUsuarioL(Label usuarioL) {
		this.usuarioL = usuarioL;
	}

	public Label getDescripcionL() {
		return descripcionL;
	}

	public void setDescripcionL(Label descripcionL) {
		this.descripcionL = descripcionL;
	}

	public Label getFotoPerfilL() {
		return fotoPerfilL;
	}

	public void setFotoPerfilL(Label fotoPerfilL) {
		this.fotoPerfilL = fotoPerfilL;
	}

	public Label getFotoFondoL() {
		return fotoFondoL;
	}

	public void setFotoFondoL(Label fotoFondoL) {
		this.fotoFondoL = fotoFondoL;
	}

	public TextField getNombreTF() {
		return nombreTF;
	}

	public void setNombreTF(TextField nombreTF) {
		this.nombreTF = nombreTF;
	}

	public TextField getUsuarioTF() {
		return usuarioTF;
	}

	public void setUsuarioTF(TextField usuarioTF) {
		this.usuarioTF = usuarioTF;
	}

	public TextField getFotoPerfilTF() {
		return fotoPerfilTF;
	}

	public void setFotoPerfilTF(TextField fotoPerfilTF) {
		this.fotoPerfilTF = fotoPerfilTF;
	}

	public TextArea getDescripcionTA() {
		return descripcionTA;
	}

	public void setDescripcionTA(TextArea descripcionTA) {
		this.descripcionTA = descripcionTA;
	}

	public Button getGuardarB() {
		return guardarB;
	}

	public void setGuardarB(Button guardarB) {
		this.guardarB = guardarB;
	}

	public TextField getFotoFondoTF() {
		return fotoFondoTF;
	}

	public void setFotoFondoTF(TextField fotoFondoTF) {
		this.fotoFondoTF = fotoFondoTF;
	}

	public Button getCancelarGuardado() {
		return cancelarGuardado;
	}

	public void setCancelarGuardado(Button cancelarGuardado) {
		this.cancelarGuardado = cancelarGuardado;
	}
	

}