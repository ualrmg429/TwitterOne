package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaVertweetsdeunhashtag;

public class Vertweetsdeunhashtag extends VistaVertweetsdeunhashtag{
	// private Label _tituloHashtagListaL;
	public Tweet _Tweet; // creado a posteriori (caso curioso y compartido con Verperfil)
	public Tweetpropio _Tweetpropio;
	public Hashtag_item _hashtag;
	public HashtagAdministrador_item _hashtagAdministrador;
	public HashtagUsuarioregistrado_item _hashtagUsuarioregistrado;
	public Tweet_item _tweet;

	public Vertweetsdeunhashtag(Hashtag_item hashtag) {
		_hashtag = hashtag;
		this.getTituloHashtag().setText("#" + hashtag.has.getNombre_hashtag());
		Tweet(); // componente fijo
	}
	public Vertweetsdeunhashtag(HashtagAdministrador_item hashtagAdministrador) {
		_hashtagAdministrador = hashtagAdministrador;
		this.getTituloHashtag().setText("#" + hashtagAdministrador.has.getNombre_hashtag());

	}
	public Vertweetsdeunhashtag(HashtagUsuarioregistrado_item hashtagUsuarioregistrado) {
		_hashtagUsuarioregistrado = hashtagUsuarioregistrado;
		this.getTituloHashtag().setText("#" + hashtagUsuarioregistrado.has.getNombre_hashtag());
		
	}
	
	//Ahora mismo esto no podemos hacerlo porque no hay manera de seleccionar un hashtag desde
	//el contenido de un tweet	
//	public Vertweetsdeunhashtag(Tweet_item tweet) {
//		_tweet = tweet;
//		dcl_bd.Hashtag[] hashtags = _tweet.t.etiqueta.toArray();
//		this.getTituloHashtag().setText(hashtags[0].getNombre_hashtag());
//		Tweet();
//	}
	public void Tweet() {
		if(this._hashtagUsuarioregistrado != null) {
			this._Tweetpropio = new Tweetpropio((VertweetsdeunhashtagUsuarioregistrado) this);
			this.getPanelTweetsHashtag().as(VerticalLayout.class).add(this._Tweetpropio);
		} else {
			this._Tweet = new Tweet(this);
			this.getPanelTweetsHashtag().as(VerticalLayout.class).add(this._Tweet);
		}
		
	}
	
}