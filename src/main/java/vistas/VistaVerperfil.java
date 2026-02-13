package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.dom.Element;

@Tag("vista-verperfil")
@JsModule("./views/vista-verperfil.ts")
@CssImport("./styles/styles.css")
public class VistaVerperfil extends LitTemplate {

    @Id("nickPerfilL")
	private Label nickPerfilL;
	@Id("nombrePerfilL")
	private Label nombrePerfilL;
	@Id("descripcionPerfilL")
	private TextArea descripcionPerfilL;
	@Id("fechaPerfilL")
	private Label fechaPerfilL;
	@Id("editarPerfilB")
	private Button editarPerfilB;
	@Id("Seguir")
	private Button seguir;
	@Id("Bloquear")
	private Button bloquear;
	@Id("Eliminarusuario")
	private Button eliminarusuario;
	@Id("BanearUsuarioPerfilB")
	private Button banearUsuarioPerfilB;
	@Id("numSegPerfil")
	private Label numSegPerfil;
	@Id("numSeguidosPerfil")
	private Label numSeguidosPerfil;
	@Id("botonesAdminLayout")
	private HorizontalLayout botonesAdminLayout;
	@Id("verPostsB")
	private HorizontalLayout verPostsB;
	@Id("verMeGustasB")
	private HorizontalLayout verMeGustasB;
	@Id("listaPostsLayout")
	private Element listaPostsLayout;
	@Id("fotoPerfil_Verperfil")
	private Element fotoPerfil_Verperfil;
	@Id("fotoFondoI")
	private Element fotoFondoI;
	


	public VistaVerperfil() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getFotoFondoI() {
		return fotoFondoI;
	}

	public void setFotoFondoI(Element fotoFondoI) {
		this.fotoFondoI = fotoFondoI;
	}

	public Element getFotoPerfil_Verperfil() {
		return fotoPerfil_Verperfil;
	}

	public void setFotoPerfil_Verperfil(Element fotoPerfil_Verperfil) {
		this.fotoPerfil_Verperfil = fotoPerfil_Verperfil;
	}

	public Label getNickPerfilL() {
		return nickPerfilL;
	}

	public void setNickPerfilL(Label nickPerfilL) {
		this.nickPerfilL = nickPerfilL;
	}

	public Label getNombrePerfilL() {
		return nombrePerfilL;
	}

	public void setNombrePerfilL(Label nombrePerfilL) {
		this.nombrePerfilL = nombrePerfilL;
	}

	public TextArea getDescripcionPerfilL() {
		return descripcionPerfilL;
	}

	public void setDescripcionPerfilL(TextArea descripcionPerfilL) {
		this.descripcionPerfilL = descripcionPerfilL;
	}

	public Label getFechaPerfilL() {
		return fechaPerfilL;
	}

	public void setFechaPerfilL(Label fechaPerfilL) {
		this.fechaPerfilL = fechaPerfilL;
	}

	public Button getEditarPerfilB() {
		return editarPerfilB;
	}

	public void setEditarPerfilB(Button editarPerfilB) {
		this.editarPerfilB = editarPerfilB;
	}

	public Button getSeguir() {
		return seguir;
	}

	public void setSeguir(Button seguir) {
		this.seguir = seguir;
	}

	public Button getBloquear() {
		return bloquear;
	}

	public void setBloquear(Button bloquear) {
		this.bloquear = bloquear;
	}

	public Button getEliminarusuario() {
		return eliminarusuario;
	}

	public void setEliminarusuario(Button eliminarusuario) {
		this.eliminarusuario = eliminarusuario;
	}

	public Button getBanearUsuarioPerfilB() {
		return banearUsuarioPerfilB;
	}

	public void setBanearUsuarioPerfilB(Button banearUsuarioPerfilB) {
		this.banearUsuarioPerfilB = banearUsuarioPerfilB;
	}

	public Label getNumSegPerfil() {
		return numSegPerfil;
	}

	public void setNumSegPerfil(Label numSegPerfil) {
		this.numSegPerfil = numSegPerfil;
	}

	public Label getNumSeguidosPerfil() {
		return numSeguidosPerfil;
	}

	public void setNumSeguidosPerfil(Label numSeguidosPerfil) {
		this.numSeguidosPerfil = numSeguidosPerfil;
	}

	public HorizontalLayout getBotonesAdminLayout() {
		return botonesAdminLayout;
	}

	public void setBotonesAdminLayout(HorizontalLayout botonesAdminLayout) {
		this.botonesAdminLayout = botonesAdminLayout;
	}

	public HorizontalLayout getVerPostsB() {
		return verPostsB;
	}

	public void setVerPostsB(HorizontalLayout verPostsB) {
		this.verPostsB = verPostsB;
	}

	public HorizontalLayout getVerMeGustasB() {
		return verMeGustasB;
	}

	public void setVerMeGustasB(HorizontalLayout verMeGustasB) {
		this.verMeGustasB = verMeGustasB;
	}

	public Element getListaPostsLayout() {
		return listaPostsLayout;
	}

	public void setListaPostsLayout(Element listaPostsLayout) {
		this.listaPostsLayout = listaPostsLayout;
	}

	


	
	

}