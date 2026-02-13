package interfaz;

import vistas.VistaTweet_item;

import org.hibernate.Hibernate;
import org.hibernate.LazyInitializationException;
import org.vaadin.twitterone.AppConstants;
import org.vaadin.twitterone.MainView;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.IFrame;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.Element;

import basededatos.BDPrincipal;
import basededatos.Contenido;
import basededatos.iInvitado;
import interfaz.Invitado.huecoInvitado;
import basededatos.iUsuarioregistrado;

public class Tweet_item extends VistaTweet_item{
	/*
	private Label _nickTweetL;
	private Label _nombreTweetL;
	private Label _fechaTweetL;
	private Label _contenidoTweetL;
	private Button _comentariosTweetB;
	private Label _meGustaTweetL;
	private Label _retweetTweetL;
	private Imagen _fotoPerfilI_Tweet;
	private Imagen _fotoSubidaI;
	private Imagen _videoSubidoI;
	private Label _comentariosTweetL;
	 */
	public interfaz.Tweet _tweet;
	public Tweetpropio _tweetpropio;
	public Vercomentarios _vercomentarios;
	public Verperfil _verperfil;
	public Verperfilajeno _verperfilajeno;
	public Verperfilpropio _verperfilpropio;
	public Vertweetsdeunhashtag _vertweetsdeunhashtag;
	public basededatos.Tweet t;
	MainView MainView;

	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();

	public Tweet_item(Tweet _tweet, basededatos.Tweet t) {
		this._tweet = _tweet;
		this.t = this._iUsuarioregistrado.obtenerTweetPorId(t.getId_publicacion());
		basededatos.Usuario usbd = this._iUsuarioregistrado.obtenerUsuarioPorId(t.getEs_de().getId_autenticado());


		this.getEliminartweet().setVisible(false);
		this.getRespoteoLayout().setVisible(false);
		this.getImagenTweet().setVisible(false);
		this.getImagenTweet2().setVisible(false);
		this.getTweetCompartido().setVisible(false);

		// base de datos

		// Si se trata de un retweet de otro tweet
		if(t.getRetweeteado() != null && (t.getTexto() == null || t.getTexto().isBlank())) { // si es un retweet SIN contenido
			basededatos.Tweet tweetOriginal = _iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
			this.getRespoteoLayout().setVisible(true);
			this.getUsuarioReposteaTweetL().setText("@" + t.getEs_de().getNombre_usuario() + " reposteó");
			this.getContenidoTweetL().setValue(tweetOriginal.getTexto());
			this.getMeGustaTweetL().setText(tweetOriginal.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(tweetOriginal.recibido.size() + "");
			this.getRetweetTweetL().setText(tweetOriginal.retweet_de.size() + "");
			this.getNombreTweetL().setText("@" + tweetOriginal.getEs_de().getNombre_usuario() + "");
			this.getNickTweetL().setText(tweetOriginal.getEs_de().getNick() + "");
			this.getFechaTweetL().setText(tweetOriginal.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = tweetOriginal.getEs_de().getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);


			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(tweetOriginal.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

		} else { // si es un retweet CON contenido o un tweet original
			this.getMeGustaTweetL().setText(t.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(this.t.recibido.size() + "");
			this.getRetweetTweetL().setText(t.retweet_de.size() + "");
			this.getContenidoTweetL().setValue(t.getTexto());
			this.getNombreTweetL().setText("@" + t.getEs_de().getNombre_usuario());
			this.getNickTweetL().setText(t.getEs_de().getNick());
			this.getFechaTweetL().setText(t.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = usbd.getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);

			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(t.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

			if(t.getRetweeteado() != null) {	// si es un retweet CON contenido
				basededatos.Tweet tweetOriginal = 
						this._iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
				this.getTweetCompartido().setVisible(true);
				this.getContenidoTweetL_Original().setValue(tweetOriginal.getTexto());
				this.getNickTweetL_Original().setText(tweetOriginal.getEs_de().getNick());
				this.getNombreTweetL_Original().setText("@" + tweetOriginal.getEs_de().getNombre_usuario());

				basededatos.Contenido fotoPerfilOriginal = tweetOriginal.getEs_de().getTiene_fPerfil();
				Image img2 = null;
				if(fotoPerfilOriginal != null && fotoPerfilOriginal.getUrl() != null && fotoPerfilOriginal.getUrl() != null && !fotoPerfilOriginal.getUrl().isEmpty() && !fotoPerfilOriginal.getUrl().isBlank()) {
					img2 = new Image(fotoPerfilOriginal.getUrl(), "Foto perfil");
				} else {
					img2 = new Image(AppConstants.fPerfil, "Foto perfil");
				}

				img2.setWidth("35px");
				img2.setHeight("35px");
				img2.getStyle().set("border-radius", "50%");
				this.getFotoPerfil_TweetOriginal().as(VerticalLayout.class).add(img2);
			}
		}

		// Para cuando solo hay imagenes o videos sin contenido
		if(this.getContenidoTweetL().isEmpty()) this.getContenidoTweetL().setVisible(false);
		if(this.getContenidoTweetL_Original().isEmpty()) this.getContenidoTweetL_Original().setVisible(false);

		// componentes dinámicos
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> Verperfil());
		this.getComentarioVL().as(VerticalLayout.class).addClickListener(event -> Vercomentarios());
	}


	public Tweet_item(TweetAdministrador _tweetAdministrador, basededatos.Tweet t) {
		this._tweet = _tweetAdministrador;
		this.t = t;
		basededatos.Usuario usbd = this._iUsuarioregistrado.obtenerUsuarioPorId(t.getEs_de().getId_autenticado());

		this.getEliminartweet().setVisible(false);
		this.getRespoteoLayout().setVisible(false);
		this.getImagenTweet().setVisible(false);
		this.getTweetCompartido().setVisible(false);

		// base de datos

		// Si se trata de un retweet de otro tweet
		if(t.getRetweeteado() != null && (t.getTexto() == null || t.getTexto().isBlank())) { // si es un retweet SIN contenido
			basededatos.Tweet tweetOriginal = _iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
			this.getRespoteoLayout().setVisible(true);
			this.getUsuarioReposteaTweetL().setText("@" + t.getEs_de().getNombre_usuario() + " reposteó");
			this.getContenidoTweetL().setValue(tweetOriginal.getTexto());
			this.getMeGustaTweetL().setText(tweetOriginal.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(tweetOriginal.recibido.size() + "");
			this.getRetweetTweetL().setText(tweetOriginal.retweet_de.size() + "");
			this.getNombreTweetL().setText("@" + tweetOriginal.getEs_de().getNombre_usuario() + "");
			this.getNickTweetL().setText(tweetOriginal.getEs_de().getNick() + "");
			this.getFechaTweetL().setText(tweetOriginal.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = tweetOriginal.getEs_de().getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);


			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(tweetOriginal.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

		} else { // si es un retweet CON contenido o un tweet original
			this.getMeGustaTweetL().setText(t.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(this.t.recibido.size() + "");
			this.getRetweetTweetL().setText(t.retweet_de.size() + "");
			this.getContenidoTweetL().setValue(t.getTexto());
			this.getNombreTweetL().setText("@" + t.getEs_de().getNombre_usuario());
			this.getNickTweetL().setText(t.getEs_de().getNick());
			this.getFechaTweetL().setText(t.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = usbd.getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);

			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(t.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setWidth("100%");
					img1.setHeight("100%");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setWidth("100%");
					video.setHeight("100%");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

			if(t.getRetweeteado() != null) {	// si es un retweet CON contenido
				basededatos.Tweet tweetOriginal = 
						this._iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
				this.getTweetCompartido().setVisible(true);
				this.getContenidoTweetL_Original().setValue(tweetOriginal.getTexto());
				this.getNickTweetL_Original().setText(tweetOriginal.getEs_de().getNick());
				this.getNombreTweetL_Original().setText("@" + tweetOriginal.getEs_de().getNombre_usuario());

				basededatos.Contenido fotoPerfilOriginal = tweetOriginal.getEs_de().getTiene_fPerfil();
				Image img2 = null;
				if(fotoPerfilOriginal != null && fotoPerfilOriginal.getUrl() != null 
						&& !fotoPerfilOriginal.getUrl().isEmpty() && !fotoPerfilOriginal.getUrl().isBlank()) {
					img2 = new Image(fotoPerfilOriginal.getUrl(), "Foto perfil");
				} else {
					img2 = new Image(AppConstants.fPerfil, "Foto perfil");
				}

				img2.setWidth("35px");
				img2.setHeight("35px");
				img2.getStyle().set("border-radius", "50%");
				this.getFotoPerfil_TweetOriginal().as(VerticalLayout.class).add(img2);
			}
		}
		// Para cuando solo hay imagenes o videos sin contenido
		if(this.getContenidoTweetL().isEmpty()) this.getContenidoTweetL().setVisible(false);
		if(this.getContenidoTweetL_Original().isEmpty()) this.getContenidoTweetL_Original().setVisible(false);

	}

	// solucion oficial
	public Tweet_item(Tweetpropio _tweetpropio, basededatos.Tweet t) {
		this._tweet = _tweetpropio;
		this.t = this._iUsuarioregistrado.obtenerTweetPorId(t.getId_publicacion());
		basededatos.Usuario usbd = this._iUsuarioregistrado.obtenerUsuarioPorId(t.getEs_de().getId_autenticado());
		this.getEliminartweet().setVisible(false);
		this.getRespoteoLayout().setVisible(false);
		this.getImagenTweet().setVisible(false);
		this.getTweetCompartido().setVisible(false);

		// base de datos

		// Si se trata de un retweet de otro tweet
		if(t.getRetweeteado() != null && (t.getTexto() == null || t.getTexto().isBlank())) { // si es un retweet SIN contenido
			basededatos.Tweet tweetOriginal = _iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
			this.getRespoteoLayout().setVisible(true);
			this.getUsuarioReposteaTweetL().setText("@" + t.getEs_de().getNombre_usuario() + " reposteó");
			this.getContenidoTweetL().setValue(tweetOriginal.getTexto());
			this.getMeGustaTweetL().setText(tweetOriginal.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(this.t.recibido.size() + "");
			this.getRetweetTweetL().setText(tweetOriginal.retweet_de.size() + "");
			this.getNombreTweetL().setText("@" + tweetOriginal.getEs_de().getNombre_usuario() + "");
			this.getNickTweetL().setText(tweetOriginal.getEs_de().getNick() + "");
			this.getFechaTweetL().setText(tweetOriginal.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = tweetOriginal.getEs_de().getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);

			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(tweetOriginal.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

		} else { // si es un retweet CON contenido o un tweet original
			this.getMeGustaTweetL().setText(t.recibe_me_gusta_de.size() + "");
			this.getRetweetTweetL().setText(t.retweet_de.size() + "");
			this.getComentariosTweetL().setText(this.t.recibido.size() + "");
			this.getContenidoTweetL().setValue(t.getTexto());
			this.getNombreTweetL().setText("@" + t.getEs_de().getNombre_usuario());
			this.getNickTweetL().setText(t.getEs_de().getNick());
			this.getFechaTweetL().setText(t.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = usbd.getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);

			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(t.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

			if(t.getRetweeteado() != null) {	// si es un retweet CON contenido
				basededatos.Tweet tweetOriginal = 
						this._iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
				this.getTweetCompartido().setVisible(true);
				this.getContenidoTweetL_Original().setValue(tweetOriginal.getTexto());
				this.getNickTweetL_Original().setText(tweetOriginal.getEs_de().getNick());
				this.getNombreTweetL_Original().setText("@" + tweetOriginal.getEs_de().getNombre_usuario());

				basededatos.Contenido fotoPerfilOriginal = tweetOriginal.getEs_de().getTiene_fPerfil();
				Image img2 = null;
				if(fotoPerfilOriginal != null && fotoPerfilOriginal.getUrl() != null && !fotoPerfilOriginal.getUrl().isEmpty() && !fotoPerfilOriginal.getUrl().isBlank()) {
					img2 = new Image(fotoPerfilOriginal.getUrl(), "Foto perfil");
				} else {
					img2 = new Image(AppConstants.fPerfil, "Foto perfil");
				}

				img2.setWidth("35px");
				img2.setHeight("35px");
				img2.getStyle().set("border-radius", "50%");
				this.getFotoPerfil_TweetOriginal().as(VerticalLayout.class).add(img2);
			}
		}
		// Para cuando solo hay imagenes o videos sin contenido
		if(this.getContenidoTweetL().isEmpty()) this.getContenidoTweetL().setVisible(false);
		if(this.getContenidoTweetL_Original().isEmpty()) this.getContenidoTweetL_Original().setVisible(false);
	}

	public Tweet_item(basededatos.Tweet tweet, basededatos.Tweet t) {
		this._tweet = _tweetpropio;
		this.t = t;
		basededatos.Usuario usbd = this._iUsuarioregistrado.obtenerUsuarioPorId(t.getEs_de().getId_autenticado());

		this.getEliminartweet().setVisible(false);
		this.getRespoteoLayout().setVisible(false);
		this.getImagenTweet().setVisible(false);
		this.getTweetCompartido().setVisible(false);

		// base de datos

		// Si se trata de un retweet de otro tweet
		if(t.getRetweeteado() != null && (t.getTexto() == null || t.getTexto().isBlank())) { // si es un retweet SIN contenido
			basededatos.Tweet tweetOriginal = _iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
			this.getRespoteoLayout().setVisible(true);
			this.getUsuarioReposteaTweetL().setText("@" + t.getEs_de().getNombre_usuario() + " reposteó");
			this.getContenidoTweetL().setValue(tweetOriginal.getTexto());
			this.getMeGustaTweetL().setText(tweetOriginal.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(tweetOriginal.recibido.size() + "");
			this.getRetweetTweetL().setText(tweetOriginal.retweet_de.size() + "");
			this.getNombreTweetL().setText("@" + tweetOriginal.getEs_de().getNombre_usuario() + "");
			this.getNickTweetL().setText(tweetOriginal.getEs_de().getNick() + "");
			this.getFechaTweetL().setText(tweetOriginal.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = tweetOriginal.getEs_de().getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);


			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(tweetOriginal.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

		} else { // si es un retweet CON contenido o un tweet original
			this.getMeGustaTweetL().setText(t.recibe_me_gusta_de.size() + "");
			this.getComentariosTweetL().setText(this.t.recibido.size() + "");
			this.getRetweetTweetL().setText(t.retweet_de.size() + "");
			this.getContenidoTweetL().setValue(t.getTexto());
			this.getNombreTweetL().setText("@" + t.getEs_de().getNombre_usuario());
			this.getNickTweetL().setText(t.getEs_de().getNick());
			this.getFechaTweetL().setText(t.getFecha_publicacion().toString());

			basededatos.Contenido fotoPerfil = usbd.getTiene_fPerfil();
			Image img = null;
			if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
				img = new Image(fotoPerfil.getUrl(), "Foto perfil");
			} else {
				img = new Image(AppConstants.fPerfil, "Foto perfil");
			}

			img.setWidth("35px");
			img.setHeight("35px");
			img.getStyle().set("border-radius", "50%");
			this.getFotoPerfil_Tweet().as(VerticalLayout.class).add(img);

			basededatos.Contenido[] contenidosTweet = _iInvitado.cargarContenidoTweet(t.getId_publicacion());
			if(contenidosTweet != null) { // caso con fotos o videos varios	
				this.getImagenTweet().setVisible(true);	

				basededatos.Contenido contenido1 = contenidosTweet[0];
				if(contenido1.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getImagenTweet().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido1.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getImagenTweet().as(VerticalLayout.class).add(video);
				}


				if(contenidosTweet.length > 1) { // si son varios
					this.getImagenTweet2().setVisible(true);	
					basededatos.Contenido contenido2 = contenidosTweet[1];
					if(contenido2.getTipo().equals("Imagen")) {
						Image img1 = new Image(contenido1.getUrl(), "Foto 1");
						this.getImagenTweet2().as(VerticalLayout.class).add(img1);
						img1.setMaxWidth("400px");
						img1.setMaxHeight("200px");
					} else if(contenido2.getTipo().equals("Video")) {
						IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
						video.setMaxWidth("400px");
						video.setMaxHeight("200px");
						this.getImagenTweet2().as(VerticalLayout.class).add(video);
					}

				}			
			} 

			if(t.getRetweeteado() != null) {	// si es un retweet CON contenido
				basededatos.Tweet tweetOriginal = 
						this._iUsuarioregistrado.obtenerTweetPorId(t.getRetweeteado().getId_publicacion());
				this.getTweetCompartido().setVisible(true);
				this.getContenidoTweetL_Original().setValue(tweetOriginal.getTexto());
				this.getNickTweetL_Original().setText(tweetOriginal.getEs_de().getNick());
				this.getNombreTweetL_Original().setText("@" + tweetOriginal.getEs_de().getNombre_usuario());

				basededatos.Contenido fotoPerfilOriginal = tweetOriginal.getEs_de().getTiene_fPerfil();
				Image img2 = null;
				if(fotoPerfilOriginal != null && fotoPerfilOriginal.getUrl() != null && !fotoPerfilOriginal.getUrl().isEmpty() && !fotoPerfilOriginal.getUrl().isBlank()) {
					img2 = new Image(fotoPerfilOriginal.getUrl(), "Foto perfil");
				} else {
					img2 = new Image(AppConstants.fPerfil, "Foto perfil");
				}

				img2.setWidth("35px");
				img2.setHeight("35px");
				img2.getStyle().set("border-radius", "50%");
				this.getFotoPerfil_TweetOriginal().as(VerticalLayout.class).add(img2);
			}
		}
		// Para cuando solo hay imagenes o videos sin contenido
		if(this.getContenidoTweetL().isEmpty()) this.getContenidoTweetL().setVisible(false);
		if(this.getContenidoTweetL_Original().isEmpty()) this.getContenidoTweetL_Original().setVisible(false);
	}


	public void Vercomentarios() {
		this._vercomentarios = new Vercomentarios(this);
		huecoInvitado.Hueco.as(VerticalLayout.class).removeAll();
		huecoInvitado.Hueco.as(VerticalLayout.class).add(this._vercomentarios);
		huecoInvitado.Anterior = this._vercomentarios;
	}

	public void Verperfil() {
		this._verperfil = new Verperfil(this);

		huecoInvitado.Hueco.as(VerticalLayout.class).removeAll();
		huecoInvitado.Hueco.as(VerticalLayout.class).add(this._verperfil);
		huecoInvitado.Anterior = this._verperfil;
	}

	private static String convertirUrlYouTubeAEmbed(String url) {
		if (url == null) return null;

		try {
			// Si es del tipo "youtu.be/VIDEO_ID"
			if (url.contains("youtu.be/")) {
				String videoId = url.substring(url.lastIndexOf("/") + 1);
				return "https://www.youtube.com/embed/" + videoId;
			}

			// Si es del tipo "youtube.com/watch?v=VIDEO_ID"
			if (url.contains("youtube.com/watch")) {
				String[] partes = url.split("v=");
				if (partes.length > 1) {
					String videoId = partes[1].split("&")[0]; // Por si tiene otros parámetros
					return "https://www.youtube.com/embed/" + videoId;
				}
			}
		} catch (Exception e) {
			// Manejar errores si quieres
		}

		return url; // Devuelve la original si no puede convertir
	}



	//Ahora mismo esto no podemos hacerlo porque no hay manera de seleccionar un hashtag desde
	//el contenido de un tweet	
	//	public void Vertweetsdeunhashtag() {
	//		this._vertweetsdeunhashtag = new Vertweetsdeunhashtag(this);
	//		huecoInvitado.Hueco.removeAll();
	//		huecoInvitado.Hueco.add(this._vertweetsdeunhashtag);
	//		huecoInvitado.Anterior = this._vertweetsdeunhashtag;
	//	}
}