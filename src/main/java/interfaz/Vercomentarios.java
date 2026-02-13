package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaVercomentarios;

public class Vercomentarios extends VistaVercomentarios{
	private Tweet_item _tweetComentario;
	// private Label _comentarioTituloL;
	public Tweet_item _tweet;
	public Comentario _comentario;

	public Vercomentarios(Tweet_item _tweet) {
		this._tweet = _tweet;
		this.getResponderTweetLayout().setVisible(false);

		this._tweet.getStyle()
		.set("position", "absolute")
		.set("width", "100%")
		.set("height", "100%");

		// Simplifica al tweet
		this._tweet.getImagenTweet().setVisible(false);
		this._tweet.getImagenTweet2().setVisible(false);


		this.getTweetLayout().add(this._tweet);
		Comentario();
	}
	public Vercomentarios(Tweetpropio_item _tweetpropio) {
		this._tweet = _tweetpropio;
		this.getResponderTweetLayout().setVisible(false);

		this._tweet.getStyle()
		.set("position", "absolute")
		.set("width", "100%")
		.set("height", "100%");;

		// Simplifica al tweet
		this._tweet.getImagenTweet().setVisible(false);
		this._tweet.getImagenTweet2().setVisible(false);

		this.getTweetLayout().add(this._tweet);
	}

	public Vercomentarios(TweetAdministrador_item _tweetAdministrador) {
		this._tweet = _tweetAdministrador;
		this._tweet.getEliminartweet().setVisible(false);
		this.getResponderTweetLayout().setVisible(false);
		this._tweet.getStyle()
		.set("position", "absolute")
		.set("width", "100%")
		.set("height", "100%");;

		// Simplifica al tweet
		this._tweet.getImagenTweet().setVisible(false);
		this._tweet.getImagenTweet2().setVisible(false);

		this.getTweetLayout().add(_tweet);
	}

	public void Comentario() {
		this._comentario = new Comentario(this);
		this.getListaComentariosLayout().as(VerticalLayout.class).add(this._comentario);
	}

}