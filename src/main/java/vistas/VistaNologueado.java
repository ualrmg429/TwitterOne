package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-nologueado")
@JsModule("./views/vista-nologueado.ts")
public class VistaNologueado extends LitTemplate {

    @Id("crearCuentaB")
	private Button crearCuentaB;
	@Id("iniciarSesionB_UsuarioNoRegistrado")
	private Button iniciarSesionB_UsuarioNoRegistrado;
	@Id("iniciarGoogleB_UsuarioNoRegistrado")
	private Button iniciarGoogleB_UsuarioNoRegistrado;
	@Id("iniciarInvitadoB")
	private Button iniciarInvitadoB;
	@Id("verHashtagsB2")
	private Button verHashtagsB2;
	@Id("verUsuariosB2")
	private Button verUsuariosB2;
	@Id("inicioInvitadoB")
	private Button inicioInvitadoB;
	@Id("iniciarSesionB_UsuarioInvitado")
	private Button iniciarSesionB_UsuarioInvitado;
	@Id("registrarseB")
	private Button registrarseB;
	@Id("verUsuariosB")
	private Button verUsuariosB;
	@Id("verHashtagsB")
	private Button verHashtagsB;
	@Id("panelIzquierdoInvitado")
	private Element panelIzquierdoInvitado;
	@Id("iconoPajaroLayout")
	private Element iconoPajaroLayout;
	@Id("presentacionInvitadoLayout")
	private Element presentacionInvitadoLayout;
	@Id("menuNoRegistradoLayout")
	private Element menuNoRegistradoLayout;
	@Id("huecoDerecho")
	private Element huecoDerecho;
	@Id("hueco")
	private Element hueco;

	
	
	public Element getHuecoDerecho() {
		return huecoDerecho;
	}



	public void setHuecoDerecho(Element huecoDerecho) {
		this.huecoDerecho = huecoDerecho;
	}



	public Element getHueco() {
		return hueco;
	}



	public void setHueco(Element hueco) {
		this.hueco = hueco;
	}



	public Button getCrearCuentaB() {
		return crearCuentaB;
	}



	public Button getIniciarSesionB_UsuarioNoRegistrado() {
		return iniciarSesionB_UsuarioNoRegistrado;
	}



	public Button getIniciarGoogleB_UsuarioNoRegistrado() {
		return iniciarGoogleB_UsuarioNoRegistrado;
	}



	public Button getIniciarInvitadoB() {
		return iniciarInvitadoB;
	}



	public Button getVerHashtagsB2() {
		return verHashtagsB2;
	}



	public Button getVerUsuariosB2() {
		return verUsuariosB2;
	}



	public Button getInicioInvitadoB() {
		return inicioInvitadoB;
	}



	public Button getIniciarSesionB_UsuarioInvitado() {
		return iniciarSesionB_UsuarioInvitado;
	}



	public Button getRegistrarseB() {
		return registrarseB;
	}



	public Button getVerUsuariosB() {
		return verUsuariosB;
	}



	public Button getVerHashtagsB() {
		return verHashtagsB;
	}


	public Element getPanelIzquierdoInvitado() {
		return panelIzquierdoInvitado;
	}



	public Element getIconoPajaroLayout() {
		return iconoPajaroLayout;
	}



	public Element getMenuNoRegistradoLayout() {
		return menuNoRegistradoLayout;
	}



	public Element getPresentacionInvitadoLayout() {
		return presentacionInvitadoLayout;
	}



	public VistaNologueado() {
		iniciarGoogleB_UsuarioNoRegistrado.addClickListener(e -> 
    	iniciarGoogleB_UsuarioNoRegistrado.getUI().ifPresent(ui -> 
    		ui.getPage().setLocation("/oauth2/authorization/google")
    	)
	);
    }



	public void setCrearCuentaB(Button crearCuentaB) {
		this.crearCuentaB = crearCuentaB;
	}



	public void setIniciarSesionB_UsuarioNoRegistrado(Button iniciarSesionB_UsuarioNoRegistrado) {
		this.iniciarSesionB_UsuarioNoRegistrado = iniciarSesionB_UsuarioNoRegistrado;
	}



	public void setIniciarGoogleB_UsuarioNoRegistrado(Button iniciarGoogleB_UsuarioNoRegistrado) {
		this.iniciarGoogleB_UsuarioNoRegistrado = iniciarGoogleB_UsuarioNoRegistrado;
	}



	public void setIniciarInvitadoB(Button iniciarInvitadoB) {
		this.iniciarInvitadoB = iniciarInvitadoB;
	}



	public void setVerHashtagsB2(Button verHashtagsB2) {
		this.verHashtagsB2 = verHashtagsB2;
	}



	public void setVerUsuariosB2(Button verUsuariosB2) {
		this.verUsuariosB2 = verUsuariosB2;
	}



	public void setInicioInvitadoB(Button inicioInvitadoB) {
		this.inicioInvitadoB = inicioInvitadoB;
	}



	public void setIniciarSesionB_UsuarioInvitado(Button iniciarSesionB_UsuarioInvitado) {
		this.iniciarSesionB_UsuarioInvitado = iniciarSesionB_UsuarioInvitado;
	}



	public void setRegistrarseB(Button registrarseB) {
		this.registrarseB = registrarseB;
	}



	public void setVerUsuariosB(Button verUsuariosB) {
		this.verUsuariosB = verUsuariosB;
	}



	public void setVerHashtagsB(Button verHashtagsB) {
		this.verHashtagsB = verHashtagsB;
	}



	public void setPanelIzquierdoInvitado(Element panelIzquierdoInvitado) {
		this.panelIzquierdoInvitado = panelIzquierdoInvitado;
	}



	public void setIconoPajaroLayout(Element iconoPajaroLayout) {
		this.iconoPajaroLayout = iconoPajaroLayout;
	}



	public void setMenuNoRegistradoLayout(Element menuNoRegistradoLayout) {
		this.menuNoRegistradoLayout = menuNoRegistradoLayout;
	}



	public void setPresentacionInvitadoLayout(Element presentacionInvitadoLayout) {
		this.presentacionInvitadoLayout = presentacionInvitadoLayout;
	}



	
	
	

}