package interfaz;

import java.util.Arrays;

import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Verperfilajeno extends Verperfil  { // extend cambiado manualmente por clase inexistente
	/*
	private event _bloquear;
	private event _seguir;
	*/
	public UsuarioUsuarioregistrado_item _usuarioUsuarioregistrado;
	public Tweetajeno_item _tweetajeno_item;
	public Tweetajeno _tweetajeno;
	basededatos.Usuario usu;
	basededatos.Usuario usbd;
	public boolean bloqueado;
	public boolean seguido;
	public boolean bloqueador;
	
	public Verperfilajeno(UsuarioUsuarioregistrado_item _usuarioUsuarioregistrado) {
		super(_usuarioUsuarioregistrado);
		this._usuarioUsuarioregistrado = _usuarioUsuarioregistrado;
		this.getSeguir().setVisible(true);
		this.getBloquear().setVisible(true);
		Tweetajeno();
		
		this.usbd = _iUsuarioregistrado.obtenerUsuarioPorId
				(this._usuarioUsuarioregistrado._usuarioUsuarioregistrado.
						_verusuariosUsuarioregistrado._usuarioregistrado.u.getId_autenticado()); // Obtiene al actual
		
		this.usu = _iUsuarioregistrado.obtenerUsuarioPorId
				(this._usuarioUsuarioregistrado.usu.getId_autenticado());
		
		this.bloqueador = Arrays.stream(usbd.bloqueado_por.toArray())
			    .anyMatch(o -> ((basededatos.Usuario) o).getId_autenticado() == usu.getId_autenticado());
		
		// Si has sido bloqueado y has conseguido entrar...
		if(bloqueador == true) {
			this.getSeguir().setVisible(false);
			this.getSeguir().setVisible(false);
			this.getFotoFondoI().removeAllChildren();
			this.getFotoPerfil_Verperfil().removeAllChildren();
			this.getVerPostsB().setVisible(false);
			this.getVerMeGustasB().setVisible(false);
			this.getNickPerfilL().setVisible(false);
			this.getNombrePerfilL().setVisible(false);
			this.getDescripcionPerfilL().setValue("FUISTE BLOQUEADO POR ESTE USUARIO");
			
		}
		
		this.seguido = Arrays.stream(usbd.seguidor_de.toArray())
			    .anyMatch(o -> ((basededatos.Usuario) o).getId_autenticado() == usu.getId_autenticado());
		
		this.bloqueado = Arrays.stream(usbd.bloquea_a.toArray())
		    .anyMatch(o -> ((basededatos.Usuario) o).getId_autenticado() == usu.getId_autenticado());
		
		
		this.getSeguir().setText(seguido ? "Dejar de seguir" : "Seguir");
		this.getBloquear().setText(bloqueado ? "Desbloquear" : "Bloquear");
		
		// componentes dinamicos
		this.getVerPostsB().addClickListener(event -> Verpostsajenos());
		this.getVerMeGustasB().addClickListener(event -> Vermegustasajenos());
		this.getBloquear().addClickListener(event -> Bloquear());
		this.getSeguir().addClickListener(event -> Seguir());
	}
	
	public Verperfilajeno(Tweetajeno_item _tweetajeno_item) {
		super(_tweetajeno_item);
		this._tweetajeno_item = _tweetajeno_item;
		this.getSeguir().setVisible(true);
		this.getBloquear().setVisible(true);
		Tweetajeno();
		

		
		this.usbd = _iUsuarioregistrado.obtenerUsuarioPorId
				(Usuarioregistrado.huecoUsuarioRegistrado.instancia.u.getId_autenticado());
		
		this.usu = _iUsuarioregistrado.obtenerUsuarioPorId
				(this._tweetajeno_item.t.getEs_de().getId_autenticado());
		
		this.seguido = Arrays.stream(usbd.seguidor_de.toArray())
			    .anyMatch(o -> ((basededatos.Usuario) o).getId_autenticado() == usu.getId_autenticado());
		
		this.bloqueado = Arrays.stream(usbd.bloquea_a.toArray())
		    .anyMatch(o -> ((basededatos.Usuario) o).getId_autenticado() == usu.getId_autenticado());
		
		this.getSeguir().setText(seguido ? "Dejar de seguir" : "Seguir");
		this.getBloquear().setText(bloqueado ? "Desbloquear" : "Bloquear");
		
		// componentes dinamicos
		this.getVerPostsB().addClickListener(event -> Verpostsajenos());
		this.getVerMeGustasB().addClickListener(event -> Vermegustasajenos());
		this.getBloquear().addClickListener(event -> Bloquear());
		this.getSeguir().addClickListener(event -> Seguir());
	}
	

	public void Vermegustasajenos() {
		this._vermegustas = true;
		
		this._tweetajeno = new Tweetajeno(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetajeno);
	}

	public void Verpostsajenos() {
		this._vermegustas = false;
		
		this._tweetajeno = new Tweetajeno(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetajeno);
	}
	
	public void Bloquear() {
		// Actualiza en BD
		_iUsuarioregistrado.bloquear(usbd.getId_autenticado(), usu.getId_autenticado());
		// RECARGA
	    usbd = _iUsuarioregistrado.obtenerUsuarioPorId(usbd.getId_autenticado());
	    // Alterna el estado local
	    bloqueado = !bloqueado;
	    this.getBloquear().setText(bloqueado ? "Desbloquear" : "Bloquear");
	}

	public void Tweetajeno() {
		this._tweetajeno = new Tweetajeno(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetajeno);
	}

	public void Seguir() {
		// Actualiza en BD
	    _iUsuarioregistrado.seguir(usbd.getId_autenticado(), usu.getId_autenticado());

	    // RECARGA
	    usbd = _iUsuarioregistrado.obtenerUsuarioPorId(usbd.getId_autenticado());
	    // Alterna el estado local
	    seguido = !seguido;
	    this.getSeguir().setText(seguido ? "Dejar de seguir" : "Seguir");
	}
	
}