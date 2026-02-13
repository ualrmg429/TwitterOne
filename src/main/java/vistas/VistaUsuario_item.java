package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-usuario_item")
@JsModule("./views/vista-usuario_item.ts")
public class VistaUsuario_item extends LitTemplate {

    @Id("nickListaUsuariosL")
	private Label nickListaUsuariosL;
	@Id("nombreListaUsuarioL")
	private Label nombreListaUsuarioL;
	@Id("nSeguidoresListaUsuarioL")
	private Label nSeguidoresListaUsuarioL;
	@Id("Seguir")
	private Button seguir;
	@Id("Eliminarusuario")
	private Button eliminarusuario;
	@Id("banearUsuarioListaB")
	private Button banearUsuarioListaB;
	@Id("usuarioLayout")
	private HorizontalLayout usuarioLayout;
	@Id("usuario")
	private Element usuario;
	@Id("fotoPerfil")
	private Element fotoPerfil;

	public VistaUsuario_item() {
        // You can initialise any data required for the connected UI components here.
    }



	public Element getFotoPerfil() {
		return fotoPerfil;
	}

	public void setFotoPerfil(Element fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}

	public Label getNickListaUsuariosL() {
		return nickListaUsuariosL;
	}

	public void setNickListaUsuariosL(Label nickListaUsuariosL) {
		this.nickListaUsuariosL = nickListaUsuariosL;
	}

	public Label getNombreListaUsuarioL() {
		return nombreListaUsuarioL;
	}

	public void setNombreListaUsuarioL(Label nombreListaUsuarioL) {
		this.nombreListaUsuarioL = nombreListaUsuarioL;
	}

	public Label getnSeguidoresListaUsuarioL() {
		return nSeguidoresListaUsuarioL;
	}

	public void setnSeguidoresListaUsuarioL(Label nSeguidoresListaUsuarioL) {
		this.nSeguidoresListaUsuarioL = nSeguidoresListaUsuarioL;
	}

	public Button getSeguir() {
		return seguir;
	}

	public void setSeguir(Button seguir) {
		this.seguir = seguir;
	}

	public Button getEliminarusuario() {
		return eliminarusuario;
	}

	public void setEliminarusuario(Button eliminarusuario) {
		this.eliminarusuario = eliminarusuario;
	}

	public Button getBanearUsuarioListaB() {
		return banearUsuarioListaB;
	}

	public void setBanearUsuarioListaB(Button banearUsuarioListaB) {
		this.banearUsuarioListaB = banearUsuarioListaB;
	}

	public HorizontalLayout getUsuarioLayout() {
		return usuarioLayout;
	}

	public void setUsuarioLayout(HorizontalLayout usuarioLayout) {
		this.usuarioLayout = usuarioLayout;
	}

	public Element getUsuario() {
		return usuario;
	}

	public void setUsuario(Element usuario) {
		this.usuario = usuario;
	}

}