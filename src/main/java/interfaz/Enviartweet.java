package interfaz;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaEnviartweet;
import basededatos.BDPrincipal;

public class Enviartweet extends VistaEnviartweet{
	/*
	private TextField _contenidoEnvioTF;
	private Button _cerrarEnvioB;
	private Button _postearB;
	public Usuarioregistrado _usuarioregistrado;
	*/
	public Usuarioregistrado _usuarioregistrado;
	
	public Enviartweet(Usuarioregistrado usuarioregistrado) {
		_usuarioregistrado = usuarioregistrado;
		basededatos.Usuario usubd = 
				this._usuarioregistrado._iUsuarioregistrado.obtenerUsuarioPorId(this._usuarioregistrado.u.getId_autenticado());
		
		basededatos.Contenido fotoPerfil = usubd.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		this.getFotoPerfil_Postear().as(VerticalLayout.class).add(img);
		img.setWidth("100%");
		img.setHeight("100%");
		
		this.getPostearB().setEnabled(false); // Desactivado al principio
	    this.getContenidoTweet().addValueChangeListener(event -> {
	        String contenido = event.getValue().trim();
	        this.getPostearB().setEnabled(!contenido.isEmpty());
	    });
		
		this.getCerrar().as(VerticalLayout.class).addClickListener(event -> {
			this._usuarioregistrado.MainView.removeAll();
			this._usuarioregistrado.MainView.add(this._usuarioregistrado);
		});
		
		this.getPostearB().addClickListener(event -> {
			this._usuarioregistrado._iUsuarioregistrado.crearTweet(this._usuarioregistrado.u.getId_autenticado(), this.getContenidoTweet().getValue());
			// RECARGA
			basededatos.Usuario ubd = this._usuarioregistrado._iUsuarioregistrado.obtenerUsuarioPorId
					(this._usuarioregistrado.u.getId_autenticado());
			Usuarioregistrado ur = new Usuarioregistrado(this._usuarioregistrado.MainView, ubd);
			this._usuarioregistrado.MainView.removeAll();
			this._usuarioregistrado.MainView.add(ur);	
		});
	}
}