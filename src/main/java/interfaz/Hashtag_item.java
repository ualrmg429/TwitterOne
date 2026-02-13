package interfaz;


import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaHashtag_item;

public class Hashtag_item extends VistaHashtag_item{
	/*
	private Label _tituloHashtagL;
	private Label _nTweetHashtagL;
	*/
	public Hashtag _hashtag;
	public Vertweetsdeunhashtag _vertweetsdeunhashtag;
	public basededatos.Hashtag has;

	public void Vertweetsdeunhashtag() {
		this._vertweetsdeunhashtag = new Vertweetsdeunhashtag(this);
		this._hashtag._verhashtags._invitado.getHueco().as(VerticalLayout.class).removeAll();
		this._hashtag._verhashtags._invitado.getHueco().as(VerticalLayout.class).add(this._vertweetsdeunhashtag);
	}
	public Hashtag_item(Hashtag hashtag, basededatos.Hashtag has) {
		_hashtag = hashtag;
		this.has = has;
		
		//base de datos
		
		this.getTitulo().setText(has.getNombre_hashtag());
		this.getNum_tweets().setText(has.tiene.size() + " " + (has.tiene.size() == 1 ? "tweet" : "tweets"));
		
		//componentes dinamicos
		this.getHashtagLayout().addClickListener(event -> Vertweetsdeunhashtag());
	}
	public Hashtag_item(HashtagUsuarioregistrado _hashtagUsuarioregistrado, basededatos.Hashtag has) {
		_hashtag = _hashtagUsuarioregistrado;
		this.has = has;
		
		//base de datos
		
		this.getTitulo().setText(has.getNombre_hashtag());
		this.getNum_tweets().setText(has.tiene.size() + " " + (has.tiene.size() == 1 ? "tweet" : "tweets"));

	}
	public Hashtag_item(HashtagAdministrador _hashtagAdministrador, basededatos.Hashtag has) {
		_hashtag = _hashtagAdministrador;
		this.has = has;
		
		//base de datos
		
		this.getTitulo().setText(has.getNombre_hashtag());
		this.getNum_tweets().setText(has.tiene.size() + " " + (has.tiene.size() == 1 ? "tweet" : "tweets"));

	}
}