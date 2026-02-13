package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class TweetAdministrador extends Tweet {
	public VermuroAdministrador _vermuroAdministrador;
	/* Estas clases no existen actualmente, se unieron en VerperfildeusuarioAdministrador
	public VermegustasAdministrador _vermegustasAdministrador;
	public VerpostsAdministrador _verpostsAdministrador;
	*/
	public VertweetsdeunhashtagAdministrador _vertweetsdeunhashtagAdministrador;
	public VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador;
	public Vector<TweetAdministrador_item> _item = new Vector<TweetAdministrador_item>();
	
	public TweetAdministrador(VermuroAdministrador _vermuroAdministrador) {
		super(_vermuroAdministrador);
		this._vermuroAdministrador = _vermuroAdministrador;
	   	
		basededatos.Tweet[] tweets = _iInvitado.cargarTweets();
		
		for(int i = 0; i < tweets.length; i++) {
			this.getPanelTweet().as(VerticalLayout.class).add(new TweetAdministrador_item(this, 
					_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}
		
	}
	
	public TweetAdministrador(VertweetsdeunhashtagAdministrador _vertweetsdeunhashtagAdministrador) {
		super(_vertweetsdeunhashtagAdministrador);
		this._vertweetsdeunhashtagAdministrador = _vertweetsdeunhashtagAdministrador;
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsConHashtag(this._vertweetsdeunhashtagAdministrador.
						_hashtagAdministrador.has.getNombre_hashtag());
		
		for(int i = 0; i < tweets.length; i++) {
			this.getPanelTweet().as(VerticalLayout.class).add(new TweetAdministrador_item(this, 
					_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}
	   	
	}
	
	public TweetAdministrador(VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador) {
		super(_verperfildeusuarioAdministrador);
		this._verperfildeusuarioAdministrador = _verperfildeusuarioAdministrador;
		
		basededatos.Tweet[] tweets = _iInvitado.cargarTweetsPosteados(this._verperfildeusuarioAdministrador.u.getId_autenticado());
		
		for(int i = 0; i < tweets.length; i++) {
			this.getPanelTweet().as(VerticalLayout.class).add(new TweetAdministrador_item(this, 
					_iUsuarioregistrado.obtenerTweetPorId(tweets[i].getId_publicacion())));
		}
	}
}