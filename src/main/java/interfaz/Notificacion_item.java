package interfaz;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.Contenido;
import basededatos.iInvitado;
import basededatos.iUsuarioregistrado;
import vistas.VistaNotificacin_item;

public class Notificacion_item extends VistaNotificacin_item{
	/*
	private Label _mensajeNotificacionL;
	private Label _fechaNotificacionL;
	private Imagen _fotoPerfilI_Notificacion;
	*/
	public Notificacion _notificacion;

	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Notificacion_item(Notificacion notificacion, basededatos.Usuario usuario) {
	    _notificacion = notificacion;
	    basededatos.Usuario usubd = this._iUsuarioregistrado.obtenerUsuarioPorId(usuario.getId_autenticado());
	    
	    basededatos.Contenido fotoPerfil = usubd.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("35px");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
		

	    this.getNombre_usuario().setText("@" + usuario.getNombre_usuario());
	    this.getInformacion().setText("te siguió");  
	}
	
	/**
	 * Para notificaciones de mención o de retweet
	 * @param notificacion
	 */
	public Notificacion_item(Notificacion notificacion, basededatos.Tweet tweet, String tipo) {
		_notificacion = notificacion;
		basededatos.Tweet twbd = this._iUsuarioregistrado.obtenerTweetPorId(tweet.getId_publicacion());
		basededatos.Usuario usubd = this._iUsuarioregistrado.obtenerUsuarioPorId(twbd.getEs_de().getId_autenticado());
	    
		basededatos.Contenido fotoPerfil = usubd.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("35px");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
		
		
		this.getNombre_usuario().setText("@" + tweet.getEs_de().getNombre_usuario());
		
		if(tipo == "mencion") {
			this.getInformacion().setText("te mencionó en un tweet");
		} else if(tipo == "compartido") {
			this.getInformacion().setText("compartió tu tweet");
		} else {
			System.out.println("Tipo no reconocido.");
		}
		
	}
	
	
		
}