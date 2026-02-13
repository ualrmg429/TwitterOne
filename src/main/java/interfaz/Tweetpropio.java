package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Tweetpropio extends Tweet {
	// public Verpostpropios _verpostpropios; Esta clase ya no existe
	public Verperfilpropio _verperfilpropio;
	public Vector<Tweetpropio_item> _item = new Vector<Tweetpropio_item>();
	
	
	public Tweetpropio(Verperfilpropio _verperfilpropio) {
		super(_verperfilpropio);
		this._verperfilpropio = _verperfilpropio;
		this.getPanelTweet().as(VerticalLayout.class).removeAll();
		
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsPosteados(this._verperfilpropio.u.getId_autenticado());
		
		for(int i = 0; i < tweets.length; i++) {
			
			this.getPanelTweet().as(VerticalLayout.class).add(new Tweetpropio_item(this,
					_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}
	}
	
	public Tweetpropio(VertweetsdeunhashtagUsuarioregistrado _vertweetsdeunhashtagUsuarioregistrado) {
		super(_vertweetsdeunhashtagUsuarioregistrado);
		this._vertweetsdeunhashtagUsuarioregistrado = _vertweetsdeunhashtagUsuarioregistrado;
		this.getPanelTweet().as(VerticalLayout.class).removeAll();
	    
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsConHashtag
				(this._vertweetsdeunhashtagUsuarioregistrado._hashtagUsuarioregistrado.has.getNombre_hashtag());
		
		for(int i = 0; i < tweets.length; i++) {
			if(tweets[i].getEs_de().getId_autenticado() == this._vertweetsdeunhashtagUsuarioregistrado.
					_hashtagUsuarioregistrado._hashtagUsuarioregistrado.
					_verhashtagsUsuarioregistrado._usuarioregistrado.u.getId_autenticado()) {
				this.getPanelTweet().as(VerticalLayout.class).add(new Tweetpropio_item(this, 
						_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
			} else {
				this.getPanelTweet().as(VerticalLayout.class).add(new Tweetajeno_item(this, 
						_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
			}
			
		}
			
	}

	// Constructor para Tweetajeno
	public Tweetpropio(Verperfilajeno _verperfilajeno) {
		super(_verperfilajeno);
		this._verperfilajeno = _verperfilajeno;
		this.getPanelTweet().as(VerticalLayout.class).removeAll();
		
		
		if(!this._verperfilajeno._vermegustas) {
			basededatos.Tweet[] tweets = _iInvitado.cargarTweetsPosteados(this._verperfilajeno.u.getId_autenticado());
			
			for(int i = 0; i < tweets.length; i++) {
				this.getPanelTweet().as(VerticalLayout.class).add
				(new Tweetajeno_item(this, _iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
			}
		} else {
			basededatos.Tweet[] tweets = _iInvitado.cargarTweetsGustados(this._verperfilajeno.u.getId_autenticado());
			
			for(int i = 0; i < tweets.length; i++) {
				if(tweets[i].getEs_de().equals(Usuarioregistrado.huecoUsuarioRegistrado.instancia.u)) { // observación!
					this.getPanelTweet().as(VerticalLayout.class).add(new Tweetpropio_item(this, 
							_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
				} else {
					this.getPanelTweet().as(VerticalLayout.class).add(new Tweetajeno_item(this, 
							_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
				}
				
			}
		}
		
		
	
	}


	public Tweetpropio(VermuroUsuarioregistrado _vermuroUsuarioregistrado) {		
		super(_vermuroUsuarioregistrado);
		this._vermuroUsuarioregistrado = _vermuroUsuarioregistrado;
		
		//No hay tweets propios en el muro
//		basededatos.Tweet[] tweets = _iUsuarioregistrado.cargarTweetsMuro(this._vermuroUsuarioregistrado._usuarioregistrado.u.getId_autenticado());
//		
//		if(tweets != null) {
//			for(int i = 0; i < tweets.length; i++) {
//				this.getPanelTweet().as(VerticalLayout.class).add(new Tweetpropio_item
//						(this, _iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
//			}
//		}
		
	}
	
}