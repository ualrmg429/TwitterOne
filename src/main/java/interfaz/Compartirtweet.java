package interfaz;

import org.vaadin.twitterone.MainView;
import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import interfaz.Usuarioregistrado.huecoUsuarioRegistrado;
import vistas.VistaCompartirtweet;

public class Compartirtweet extends VistaCompartirtweet{
	/*
	private TextField _contenidoRetweetTF;
	private Tweetajeno_item _tweetACompartir;
	private Button _compartirB;
	private Button _haciaAtrasB_Compartir;
	private Imagen _fotoPerfilI_Compartir;
	*/
	public Tweetajeno_item _tweetajeno;
	
	public Compartirtweet(Tweetajeno_item tweetajeno) {
		this._tweetajeno = tweetajeno;
		this._tweetajeno.getRetweetVL().setVisible(false);
		this._tweetajeno.getRetweetTweetL().setVisible(false); 
		this._tweetajeno.getMeGustaTweetL().setVisible(false); 
		this._tweetajeno.getMeGustaVL().setVisible(false);
		this._tweetajeno.getComentarioVL().setVisible(false);
		this._tweetajeno.getComentariosTweetL().setVisible(false);
		this.getTweetCompartirLayout().as(VerticalLayout.class).add(this._tweetajeno);
		this._tweetajeno.getImagenTweet().setVisible(false);
		this._tweetajeno.getImagenTweet2().setVisible(false);
		
		
		this.getCerrarLayout().as(VerticalLayout.class).addClickListener(event -> {			
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);		
		});
		
		this.getCompartirB().addClickListener(event -> {
			huecoUsuarioRegistrado.instancia._iUsuarioregistrado.crearRetweet(huecoUsuarioRegistrado.instancia.u.getId_autenticado(), this._tweetajeno.t.getId_publicacion(), this.getContenidoRetweet().getValue());
			Component anterior = Pantalla.Anterior;
			
			// Recarga
			basededatos.Usuario ubd = huecoUsuarioRegistrado.instancia.
					_iUsuarioregistrado.obtenerUsuarioPorId(huecoUsuarioRegistrado.instancia.u.getId_autenticado());
			Usuarioregistrado ur = new Usuarioregistrado(huecoUsuarioRegistrado.instancia.MainView, ubd);
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(ur);
						//
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(anterior);
			
			
			
		});
	}
	
}