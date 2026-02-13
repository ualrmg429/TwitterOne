package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;

public class Tweetajeno extends Tweetpropio {
	public Verperfilajeno _verperfilajeno;
	// public Vermegustaspropios _vermegustaspropios; esta clase ya no existe
	public VermuroUsuarioregistrado _vermuroUsuarioregistrado;
	public VertweetsdeunhashtagUsuarioregistrado _vertweetsdeunhashtagUsuarioregistrado;
	public Verperfilpropio _verperfilpropio;
	public Vector<Tweetajeno_item> _item = new Vector<Tweetajeno_item>();
	
	public Tweetajeno(Verperfilpropio _verperfilpropio) {
		super(_verperfilpropio);
		this._verperfilpropio = _verperfilpropio;
		this.getPanelTweet().as(VerticalLayout.class).removeAll();
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsGustados(this._verperfilpropio.u.getId_autenticado());
		
		for(int i = 0; i < tweets.length; i++) {
			this.getPanelTweet().as(VerticalLayout.class).add
			(new Tweetajeno_item(this, _iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}
		
	}


	public Tweetajeno(VertweetsdeunhashtagUsuarioregistrado _vertweetsdeunhashtagUsuarioregistrado) {
		super(_vertweetsdeunhashtagUsuarioregistrado);
//		this._vertweetsdeunhashtagUsuarioregistrado = _vertweetsdeunhashtagUsuarioregistrado;
//		this.getPanelTweet().as(VerticalLayout.class).removeAll();
//		
//		basededatos.Tweet[] tweets = this._vertweetsdeunhashtagUsuarioregistrado._hashtagUsuarioregistrado._hashtagUsuarioregistrado
//				._verhashtagsUsuarioregistrado._invitado
//				._iInvitado.cargarTweetsConHashtag(this._vertweetsdeunhashtagUsuarioregistrado.
//						_hashtagUsuarioregistrado.has.getNombre_hashtag());
//		
//		for(int i = 0; i < tweets.length; i++) {
//			this.getPanelTweet().as(VerticalLayout.class).add(new Tweetajeno_item(this, tweets[i]));
//		}

	}


	public Tweetajeno(Verperfilajeno _verperfilajeno) {
		super(_verperfilajeno);
		this._verperfilajeno = _verperfilajeno;
		this.getPanelTweet().as(VerticalLayout.class).removeAll();
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsPosteados(this._verperfilajeno.u.getId_autenticado());
		
		for(int i = 0; i < tweets.length; i++) {
			this.getPanelTweet().as(VerticalLayout.class).add(new Tweetajeno_item(this, 
					_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}
	}



	public Tweetajeno(VermuroUsuarioregistrado _vermuroUsuarioregistrado) {		
		super(_vermuroUsuarioregistrado);
		this._vermuroUsuarioregistrado = _vermuroUsuarioregistrado;
		
		basededatos.Tweet[] tweets = _iUsuarioregistrado.cargarTweetsMuro(this._vermuroUsuarioregistrado._usuarioregistrado.u.getId_autenticado());
		
		if(tweets != null) {
			for(int i = 0; i < tweets.length; i++) {
				this.getPanelTweet().as(VerticalLayout.class).add
				(new Tweetajeno_item(this, _iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
			}
		}
		
	}
	
	
}