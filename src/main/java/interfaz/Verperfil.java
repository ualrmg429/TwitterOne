package interfaz;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import basededatos.iInvitado;
import basededatos.BDPrincipal;
import basededatos.iUsuarioregistrado;
import vistas.VistaVerperfil;

public class Verperfil extends VistaVerperfil{
	/*
	private Label _nickPerfilL;
	private Label _nombrePerfilL;
	private Label _descripcionPerfilL;
	private Label _fechaPerfilL;
	private Label _numSegPerfil;
	private Button _verPostsB;
	private Button _verMeGustasB;
	private Imagen _fotoFondoI;
	private Imagen _fotoPerfil_Verperfil;
	*/
	public Tweet _Tweet; // agregado (posible error en generación)
	public Usuario_item _usuario;
	public Tweet_item _tweet;
	public Tweetajeno_item _tweetajeno;
	public Tweetpropio_item _tweetpropio; 
	public TweetAdministrador_item _tweetadministrador;
	public Comentario_item _comentario;
	public Usuarioregistrado _usuarioregistrado; // para Verperfilpropio
	public boolean _vermegustas = false; // para Vermegustas
	basededatos.Usuario u;
	
	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Verperfil(Usuario_item _usuario) {
		this._usuario = _usuario;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_usuario.usu.getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null &&  !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBanearUsuarioPerfilB().setVisible(false);
		this.getEliminarusuario().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);	
		Tweet(); // componente fijo
		
		// componentes dinámicos
		this.getVerPostsB().addClickListener(event -> Verposts());
		this.getVerMeGustasB().addClickListener(event -> Vermegustas());
	}
		
	public Verperfil(Tweet_item _tweet) {
		this._tweet = _tweet;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_tweet.t.getEs_de().getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		
		this.getBotonesAdminLayout().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
		
		Tweet(); // componente fijo
		
		// componentes dinámicos
		this.getVerPostsB().addClickListener(event -> Verposts());
		this.getVerMeGustasB().addClickListener(event -> Vermegustas());
	}
		
	public Verperfil(Tweetajeno_item _tweetajeno) {
		this._tweetajeno = _tweetajeno;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_tweetajeno.t.getEs_de().getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}
	
	public Verperfil(Tweetpropio_item _tweetpropio) {
		this._tweetpropio = _tweetpropio;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_tweetpropio.t.getEs_de().getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}
	
	public Verperfil(TweetAdministrador_item _tweetadministrador) {
		this._tweetadministrador = _tweetadministrador;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_tweetadministrador.t.getEs_de().getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(true);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}
	
	public Verperfil(Comentario_item _comentario) {
		this._comentario = _comentario;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_comentario.com.getEs_de().getId_autenticado());
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
		Tweet(); // componente fijo
		this.getVerPostsB().addClickListener(event -> Verposts());
		this.getVerMeGustasB().addClickListener(event -> Vermegustas());
	}
	
	public Verperfil(ComentarioAdministrador_item _comentarioAdministrador_item) {
		this._comentario = _comentarioAdministrador_item;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_comentarioAdministrador_item.com.getEs_de().getId_autenticado());
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(true);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}
	
	public Verperfil(Usuarioregistrado _usuarioregistrado) {
		this._usuarioregistrado = _usuarioregistrado;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_usuarioregistrado.u.getId_autenticado());  
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}
	
	public Verperfil(UsuarioAdministrador_item _usuarioAdministrador) {
		this._usuario = _usuarioAdministrador;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_usuario.usu.getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && fotoFondo.getUrl() != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(true);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}

	public Verperfil(UsuarioUsuarioregistrado_item _usuarioUsuarioregistrado) {
		this._usuario = _usuarioUsuarioregistrado;
		this.u = _iUsuarioregistrado.obtenerUsuarioPorId(_usuarioUsuarioregistrado.usu.getId_autenticado());
		
		// base de datos
		this.getNombrePerfilL().setText("@" + u.getNombre_usuario());
		this.getNickPerfilL().setText(u.getNick());
		
		basededatos.Contenido fotoPerfil = this.u.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}	

		basededatos.Contenido fotoFondo = this.u.getTiene_fFondo();
		Image imgFondo = null;
		if(fotoFondo != null && fotoFondo.getUrl() != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			imgFondo = new Image(fotoFondo.getUrl(), "Foto fondo");
		} else {
			imgFondo = new Image(AppConstants.fFondo, "Foto fondo");
		}	
		
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		imgPerfil.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Verperfil().as(VerticalLayout.class).add(imgPerfil);
		
		imgFondo.setWidth("100%");
		imgFondo.setHeight("100%");
		this.getFotoFondoI().as(VerticalLayout.class).add(imgFondo);
		
		this.getDescripcionPerfilL().setValue(u.getDescripcion());
		this.getFechaPerfilL().setText("Se unió el " + u.getFecha_registro().toString());
		this.getNumSegPerfil().setText(u.seguido_por.size() + " seguidores");
		this.getNumSeguidosPerfil().setText(u.seguidor_de.size() + " seguidos");
		
		this.getBotonesAdminLayout().setVisible(false);
		this.getEditarPerfilB().setVisible(false);
		this.getSeguir().setVisible(false);
		this.getBloquear().setVisible(false);
	}

	public void Tweet() {
		this._Tweet = new Tweet(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();;
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._Tweet);
	}

	public void Vermegustas() {
		this._vermegustas = true;
		this._Tweet = new Tweet(this); // Este constructor se llama con la condicion de ver me gustas.
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._Tweet);;
	}

	public void Verposts() {
		this._vermegustas = false;
		this._Tweet = new Tweet(this); // Este constructor se llama con la condicion de no ver me gustas;
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._Tweet);;
	}
	
	
}