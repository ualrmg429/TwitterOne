package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import basededatos.iInvitado;
import basededatos.BDPrincipal;
import basededatos.iUsuarioregistrado;
import vistas.VistaTweet;

public class Tweet extends VistaTweet{
	/*
	public Verposts _verposts;
	public Vermegustas _vermegustas;
	*/
	public Vertweetsdeunhashtag _vertweetsdeunhashtag;
	public VertweetsdeunhashtagUsuarioregistrado _vertweetsdeunhashtagUsuarioregistrado;
	public Verperfil _verperfil;
	public Verperfilpropio _verperfilpropio;
	public Verperfilajeno _verperfilajeno;
	public VermuroUsuarioregistrado _vermuroUsuarioregistrado;
	public VermuroAdministrador _vermuroAdministrador;
	public Vector<Tweet_item> _item = new Vector<Tweet_item>();
	
	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	// Constructores para tweet
	public Tweet(Vertweetsdeunhashtag _vertweetsdeunhashtag) {
		this._vertweetsdeunhashtag = _vertweetsdeunhashtag;
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsConHashtag
				(this._vertweetsdeunhashtag._hashtag.has.getNombre_hashtag());
		
		for(int i = 0; i < tweets.length; i++) {
			this.getPanelTweet().as(VerticalLayout.class).add(new Tweet_item(this, 
					_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}

	}

	public Tweet(Verperfil _verperfil) { 
		this._verperfil = _verperfil;
		
		if(!this._verperfil._vermegustas) {
			basededatos.Tweet[] tweets = _iInvitado.cargarTweetsPosteados(this._verperfil.u.getId_autenticado());
			for(int i = 0; i < tweets.length; i++) {
				this.getPanelTweet().as(VerticalLayout.class).add(new Tweet_item(this, 
						_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
			}
			
		} else {
			basededatos.Tweet[] tweets = _iInvitado.cargarTweetsGustados(this._verperfil.u.getId_autenticado());
			for(int i = 0; i < tweets.length; i++) {
				this.getPanelTweet().as(VerticalLayout.class).add(new Tweet_item(this, 
						_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
			}
			
		}
			
	}
	
	
	// Constructores para tweetajeno y propio
	public Tweet(VermuroUsuarioregistrado _vermuroUsuarioregistrado) {		
		this._vermuroUsuarioregistrado = _vermuroUsuarioregistrado;
	}
	
	public Tweet(Verperfilajeno _verperfilajeno) {
		this._verperfilajeno = _verperfilajeno;
	}
	
	
	public Tweet(VertweetsdeunhashtagUsuarioregistrado _vertweetsdeunhashtagUsuarioregistrado) {
		this._vertweetsdeunhashtagUsuarioregistrado = _vertweetsdeunhashtagUsuarioregistrado;	
	}

	public Tweet(Verperfilpropio _verperfilpropio) {
		this._verperfilpropio = _verperfilpropio;
	}
	
	// Constructores para tweetadministrador
	public Tweet(VermuroAdministrador _vermuroAdministrador) {
		this._vermuroAdministrador = _vermuroAdministrador;
	}
  
	public Tweet(VertweetsdeunhashtagAdministrador _vertweetsdeunhashtagAdministrador) {
		this._vertweetsdeunhashtag = _vertweetsdeunhashtagAdministrador;
	}
  
	public Tweet(VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador) {
		this._verperfil = _verperfildeusuarioAdministrador;

	}
}