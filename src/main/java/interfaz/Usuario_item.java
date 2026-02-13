package interfaz;

import basededatos.iInvitado;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iUsuarioregistrado;
import vistas.VistaUsuario_item;
import basededatos.Contenido;

public class Usuario_item extends VistaUsuario_item {
	/*
	private Label _nickListaUsuariosL;
	private Label _nombreListaUsuarioL;
	private Label _nSeguidoresListaUsuarioL;
	private Imagen _fotoPerfil;
	*/
	public Usuario _usuario;
	// public Verposts _verposts; Esta clase ya no existe
	public Verperfil _verperfil;
	public basededatos.Usuario usu;
	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Usuario_item(Usuario _usuario, basededatos.Usuario usu) {
		this._usuario = _usuario;
		this.getBanearUsuarioListaB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getEliminarusuario().setVisible(false);
		
		//base de datos
		this.usu = _iUsuarioregistrado.obtenerUsuarioPorId(usu.getId_autenticado());
		
		basededatos.Contenido fotoPerfil = usu.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("auto");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
			
		this.getNickListaUsuariosL().setText(usu.getNick());
		this.getNombreListaUsuarioL().setText("@" + usu.getNombre_usuario());
		
		this.getnSeguidoresListaUsuarioL().setText(this.usu.seguido_por.size() + " " + (this.usu.seguido_por.size() == 1 ? "seguidor" : "seguidores"));
		
		//componentes dinamicos
		this.getUsuarioLayout().addClickListener(event -> Verposts());
	}
	
	public Usuario_item(UsuarioAdministrador _usuarioAdministrador, basededatos.Usuario usu) {
		this._usuario = _usuarioAdministrador;
		this.getBanearUsuarioListaB().setVisible(true);
		this.getSeguir().setVisible(false);
		this.getEliminarusuario().setVisible(true);
		//base de datos
		this.usu = _iUsuarioregistrado.obtenerUsuarioPorId(usu.getId_autenticado());
		
		basededatos.Contenido fotoPerfil = usu.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("auto");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
		
		this.getNickListaUsuariosL().setText(usu.getNick());
		this.getNombreListaUsuarioL().setText("@" + usu.getNombre_usuario());
		
		basededatos.Usuario[] seguidores = _iUsuarioregistrado.cargarSeguidores(usu.getId_autenticado());
		this.getnSeguidoresListaUsuarioL().setText(seguidores.length + " " + (seguidores.length == 1 ? "seguidor" : "seguidores"));

	}
	

	public Usuario_item(UsuarioUsuarioregistrado _usuarioUsuarioregistrado, basededatos.Usuario usu) {
		this._usuario = _usuarioUsuarioregistrado;
		this.getBanearUsuarioListaB().setVisible(false);
		this.getEliminarusuario().setVisible(false);
		//base de datos
		this.usu = _iUsuarioregistrado.obtenerUsuarioPorId(usu.getId_autenticado());
		
		basededatos.Contenido fotoPerfil = usu.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("auto");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
		
		this.getNickListaUsuariosL().setText(usu.getNick());
		this.getNombreListaUsuarioL().setText("@" + usu.getNombre_usuario());
		
		basededatos.Usuario[] seguidores = _iUsuarioregistrado.cargarSeguidores(usu.getId_autenticado());
		this.getnSeguidoresListaUsuarioL().setText(seguidores.length + " " + (seguidores.length == 1 ? "seguidor" : "seguidores"));

	}

	public void Verposts() {
		this._verperfil = new Verperfil(this);
		this._usuario._verusuarios._invitado.getHueco().as(VerticalLayout.class).removeAll();
		this._usuario._verusuarios._invitado.getHueco().as(VerticalLayout.class).add(_verperfil);		
	}

}