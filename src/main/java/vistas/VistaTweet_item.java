package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.icon.IronIcon;

@Tag("vista-tweet_item")
@JsModule("./views/vista-tweet_item.ts")
public class VistaTweet_item extends LitTemplate {

    @Id("respoteoLayout")
	private HorizontalLayout respoteoLayout;
	@Id("fechaTweetL")
	private Label fechaTweetL;
	@Id("nickTweetL")
	private Label nickTweetL;
	@Id("nombreTweetL")
	private Label nombreTweetL;
	@Id("contenidoTweetL")
	private TextArea contenidoTweetL;
	@Id("Eliminartweet")
	private Button eliminartweet;
	@Id("retweetTweetL")
	private Label retweetTweetL;
	@Id("comentariosTweetL")
	private Label comentariosTweetL;
	@Id("meGustaTweetL")
	private Label meGustaTweetL;
	@Id("listaComentariosLayout")
	private Element listaComentariosLayout;
	@Id("compartirLayout")
	private Element compartirLayout;
	@Id("meGustaVL")
	private Element meGustaVL;
	@Id("comentarioVL")
	private Element comentarioVL;
	@Id("retweetVL")
	private Element retweetVL;
	@Id("tweet")
	private Element tweet;
	@Id("usuarioReposteaTweetL")
	private Label usuarioReposteaTweetL;
	@Id("tweetCompartido")
	private HorizontalLayout tweetCompartido;
	@Id("nickTweetL_Original")
	private Label nickTweetL_Original;
	@Id("nombreTweetL_Original")
	private Label nombreTweetL_Original;
	@Id("contenidoTweetL_Original")
	private TextArea contenidoTweetL_Original;
	@Id("fotoPerfil_Tweet")
	private Element fotoPerfil_Tweet;
	@Id("fotoPerfil_TweetOriginal")
	private Element fotoPerfil_TweetOriginal;
	@Id("imagenTweet")
	private Element imagenTweet;
	@Id("imagenTweet2")
	private Element imagenTweet2;
	public VistaTweet_item() {
        // You can initialise any data required for the connected UI components here.
    }
	public HorizontalLayout getRespoteoLayout() {
		return respoteoLayout;
	}
	public void setRespoteoLayout(HorizontalLayout respoteoLayout) {
		this.respoteoLayout = respoteoLayout;
	}
	public Label getFechaTweetL() {
		return fechaTweetL;
	}
	public void setFechaTweetL(Label fechaTweetL) {
		this.fechaTweetL = fechaTweetL;
	}
	public Label getNickTweetL() {
		return nickTweetL;
	}
	public void setNickTweetL(Label nickTweetL) {
		this.nickTweetL = nickTweetL;
	}
	public Label getNombreTweetL() {
		return nombreTweetL;
	}
	public void setNombreTweetL(Label nombreTweetL) {
		this.nombreTweetL = nombreTweetL;
	}
	public Element getFotoPerfil_Tweet() {
		return fotoPerfil_Tweet;
	}
	public void setFotoPerfil_Tweet(Element fotoPerfil_Tweet) {
		this.fotoPerfil_Tweet = fotoPerfil_Tweet;
	}
	public TextArea getContenidoTweetL() {
		return contenidoTweetL;
	}
	public void setContenidoTweetL(TextArea contenidoTweetL) {
		this.contenidoTweetL = contenidoTweetL;
	}

	public Button getEliminartweet() {
		return eliminartweet;
	}
	public void setEliminartweet(Button eliminartweet) {
		this.eliminartweet = eliminartweet;
	}
	public Label getRetweetTweetL() {
		return retweetTweetL;
	}
	public void setRetweetTweetL(Label retweetTweetL) {
		this.retweetTweetL = retweetTweetL;
	}

	public Label getComentariosTweetL() {
		return comentariosTweetL;
	}
	public void setComentariosTweetL(Label comentariosTweetL) {
		this.comentariosTweetL = comentariosTweetL;
	}
	public Label getMeGustaTweetL() {
		return meGustaTweetL;
	}
	public void setMeGustaTweetL(Label meGustaTweetL) {
		this.meGustaTweetL = meGustaTweetL;
	}
	public Element getListaComentariosLayout() {
		return listaComentariosLayout;
	}
	public void setListaComentariosLayout(Element listaComentariosLayout) {
		this.listaComentariosLayout = listaComentariosLayout;
	}
	public Element getCompartirLayout() {
		return compartirLayout;
	}
	public void setCompartirLayout(Element compartirLayout) {
		this.compartirLayout = compartirLayout;
	}
	public Element getMeGustaVL() {
		return meGustaVL;
	}
	public void setMeGustaVL(Element meGustaVL) {
		this.meGustaVL = meGustaVL;
	}
	public Element getComentarioVL() {
		return comentarioVL;
	}
	public void setComentarioVL(Element comentarioVL) {
		this.comentarioVL = comentarioVL;
	}
	public Element getRetweetVL() {
		return retweetVL;
	}
	public void setRetweetVL(Element retweetVL) {
		this.retweetVL = retweetVL;
	}

	public Element getTweet() {
		return tweet;
	}
  
	public void setTweet(Element tweet) {
		this.tweet = tweet;
	}
	public Label getUsuarioReposteaTweetL() {
		return usuarioReposteaTweetL;
	}
	public void setUsuarioReposteaTweetL(Label usuarioReposteaTweetL) {
		this.usuarioReposteaTweetL = usuarioReposteaTweetL;
	}
	public HorizontalLayout getTweetCompartido() {
		return tweetCompartido;
	}
	public void setTweetCompartido(HorizontalLayout tweetCompartido) {
		this.tweetCompartido = tweetCompartido;
	}
	public Element getImagenTweet() {
		return imagenTweet;
	}
	public void setImagenTweet(Element imagenTweet) {
		this.imagenTweet = imagenTweet;
	}
	public Element getFotoPerfil_TweetOriginal() {
		return fotoPerfil_TweetOriginal;
	}
	public void setFotoPerfil_TweetOriginal(Element fotoPerfil_TweetOriginal) {
		this.fotoPerfil_TweetOriginal = fotoPerfil_TweetOriginal;
	}
	
	public Element getImagenTweet2() {
		return imagenTweet2;
	}
	public void setImagenTweet2(Element imagenTweet2) {
		this.imagenTweet2 = imagenTweet2;
	}
	public Label getNickTweetL_Original() {
		return nickTweetL_Original;
	}
	public void setNickTweetL_Original(Label nickTweetL_Original) {
		this.nickTweetL_Original = nickTweetL_Original;
	}
	public Label getNombreTweetL_Original() {
		return nombreTweetL_Original;
	}
	public void setNombreTweetL_Original(Label nombreTweetL_Original) {
		this.nombreTweetL_Original = nombreTweetL_Original;
	}
	public TextArea getContenidoTweetL_Original() {
		return contenidoTweetL_Original;
	}
	public void setContenidoTweetL_Original(TextArea contenidoTweetL_Original) {
		this.contenidoTweetL_Original = contenidoTweetL_Original;
	}
	
	
	
}