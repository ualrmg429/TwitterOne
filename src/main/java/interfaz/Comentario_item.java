package interfaz;

import java.text.SimpleDateFormat;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.IFrame;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.Contenido;
import interfaz.Invitado.huecoInvitado;
import vistas.VistaComentario_item;
import basededatos.Usuario;
import basededatos.iInvitado;
import basededatos.Comentario;
import basededatos.BDPrincipal;
import basededatos.iUsuarioregistrado;

public class Comentario_item extends VistaComentario_item{
	
	/*
	private Label _nickComentarioL;
	private Label _nombreComentarioL;
	private Label _fechaComentarioL;
	private Button _meGustaComentario;
	private Imagen _fotoPerfilI_Comentario;
	private Label _contenidoComentarioL;
	private Imagen _fotoSubidaI_Comentario;
	private Imagen _videoSubidoI_Comentario;
	*/
	public interfaz.Comentario _comentario;
	public Verperfil _verperfil;
	public basededatos.Comentario com;
	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Comentario_item(interfaz.Comentario comentario, basededatos.Comentario com) {
		this._comentario = comentario;
		
		this.getEliminarcomentario().setVisible(false);
		
		//base de datos
		this.com = this._iInvitado.obtenerComentarioPorId(com.getId_publicacion());
		basededatos.Usuario usubd = this._iUsuarioregistrado.obtenerUsuarioPorId(this.com.getEs_de().getId_autenticado());
		
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		
		basededatos.Contenido fotoPerfil = usubd.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("35px");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Comentario().as(VerticalLayout.class).add(img);
		
		
		this.getNickComentarioL().setText(com.getEs_de().getNick());
		this.getNombreComentarioL().setText(com.getEs_de().getNombre_usuario());
		this.getFechaComentarioL().setText(formato.format(com.getFecha_publicacion()));
		this.getContenidoComentarioL().setValue(com.getTexto());
		
		
		basededatos.Contenido[] contenidosComentario = 
				_iInvitado.cargarContenidoTweet(com.getId_publicacion()); 
		if(contenidosComentario != null) { // caso con fotos o videos varios	
			this.getContenidoSubidoComentario().setVisible(true);	

			basededatos.Contenido contenido1 = contenidosComentario[0];
			if(contenido1.getTipo().equals("Imagen")) {
				Image img1 = new Image(contenido1.getUrl(), "Foto 1");
				this.getContenidoSubidoComentario().as(VerticalLayout.class).add(img1);
				img1.setMaxWidth("400px");
				img1.setMaxHeight("200px");
			} else if(contenido1.getTipo().equals("Video")) {
				IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
				video.setMaxWidth("400px");
				video.setMaxHeight("200px");
				this.getContenidoSubidoComentario().as(VerticalLayout.class).add(video);
			}


			if(contenidosComentario.length > 1) { // si son varios
				this.getContenidoSubidoComentario2().setVisible(true);	
				basededatos.Contenido contenido2 = contenidosComentario[1];
				if(contenido2.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getContenidoSubidoComentario2().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido2.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getContenidoSubidoComentario2().as(VerticalLayout.class).add(video);
				}

			}			
		} 
		this.getMeGustaComentarioL().setText(com.recibe_me_gusta_de.size() + "");
		
		// Para cuando solo haya imagenes o videos
		if(this.getContenidoComentarioL().isEmpty()) this.getContenidoComentarioL().setVisible(false);
		
		//componentes dinámicos
		this.getFotoPerfil_Comentario().as(VerticalLayout.class).addClickListener(event -> Verperfil());
	}
  
	public Comentario_item(ComentarioAdministrador _comentarioAdministrador, basededatos.Comentario com) {
		this._comentario = _comentarioAdministrador;
	
		this.getEliminarcomentario().setVisible(true);

		//base de datos
		this.com = this._iInvitado.obtenerComentarioPorId(com.getId_publicacion());
		basededatos.Usuario usubd = this._iUsuarioregistrado.obtenerUsuarioPorId(this.com.getEs_de().getId_autenticado());
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		
		basededatos.Contenido fotoPerfil = usubd.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		
		img.setWidth("35px");
		img.setHeight("35px");
		img.getStyle().set("border-radius", "50%");
		this.getFotoPerfil_Comentario().as(VerticalLayout.class).add(img);
		
		this.getNickComentarioL().setText(com.getEs_de().getNick());
		this.getNombreComentarioL().setText(com.getEs_de().getNombre_usuario());
		this.getFechaComentarioL().setText(formato.format(com.getFecha_publicacion()));
		this.getContenidoComentarioL().setValue(com.getTexto());
		
		
		basededatos.Contenido[] contenidosComentario = 
				_iInvitado.cargarContenidoTweet(com.getId_publicacion()); 
		if(contenidosComentario != null) { // caso con fotos o videos varios	
			this.getContenidoSubidoComentario().setVisible(true);	

			basededatos.Contenido contenido1 = contenidosComentario[0];
			if(contenido1.getTipo().equals("Imagen")) {
				Image img1 = new Image(contenido1.getUrl(), "Foto 1");
				this.getContenidoSubidoComentario().as(VerticalLayout.class).add(img1);
				img1.setMaxWidth("400px");
				img1.setMaxHeight("200px");
			} else if(contenido1.getTipo().equals("Video")) {
				IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
				video.setMaxWidth("400px");
				video.setMaxHeight("200px");
				this.getContenidoSubidoComentario().as(VerticalLayout.class).add(video);
			}


			if(contenidosComentario.length > 1) { // si son varios
				this.getContenidoSubidoComentario2().setVisible(true);	
				basededatos.Contenido contenido2 = contenidosComentario[1];
				if(contenido2.getTipo().equals("Imagen")) {
					Image img1 = new Image(contenido1.getUrl(), "Foto 1");
					this.getContenidoSubidoComentario2().as(VerticalLayout.class).add(img1);
					img1.setMaxWidth("400px");
					img1.setMaxHeight("200px");
				} else if(contenido2.getTipo().equals("Video")) {
					IFrame video = new IFrame(convertirUrlYouTubeAEmbed(contenido1.getUrl()));
					video.setMaxWidth("400px");
					video.setMaxHeight("200px");
					this.getContenidoSubidoComentario2().as(VerticalLayout.class).add(video);
				}

			}			
		} 
		// Para cuando solo haya imagenes o videos
		if(this.getContenidoComentarioL().isEmpty()) this.getContenidoComentarioL().setVisible(false);
		
		this.getMeGustaComentarioL().setText(com.recibe_me_gusta_de.size() + "");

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
}