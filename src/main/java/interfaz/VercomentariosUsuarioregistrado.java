package interfaz;

import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import interfaz.Usuarioregistrado.huecoUsuarioRegistrado;

public class VercomentariosUsuarioregistrado extends Vercomentarios {
	/*
	private event _enviarcomentario;
	private TextField _contenidoComentarioTF;
	private Imagen _fotoPerfilI_VerComentarios;
	*/
	public Tweetajeno_item _tweetajeno;
	public Tweetpropio_item _tweetpropio;
	// public Comentariopropio _comentariopropio; Esta clase ya no existe
	public Comentarioajeno _comentarioajeno;

	public VercomentariosUsuarioregistrado(Tweetpropio_item _tweetpropio) {
		super(_tweetpropio);
		this._tweetpropio = _tweetpropio;
		this.getComentarioTituloL().setVisible(false);
		this.getResponderTweetLayout().setVisible(true);
		Comentarioajeno(); // componente fijo
		this.getEnviarcomentario().setEnabled(false); // Desactivado al principio
	    this.getContenidoComentarioTF().addValueChangeListener(event -> {
	        String contenido = event.getValue().trim();
	        this.getEnviarcomentario().setEnabled(!contenido.isEmpty());
	    });
		this.getEnviarcomentario().addClickListener(event -> Enviarcomentario());
	}
	
	public void Comentarioajeno() {
		this._comentarioajeno = new Comentarioajeno(this);
		this.getListaComentariosLayout().as(VerticalLayout.class).add(this._comentarioajeno);
	}

	public void Enviarcomentario() {
		VerticalLayout layout = Usuarioregistrado.huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
		huecoUsuarioRegistrado.instancia._iUsuarioregistrado.crearComentario(huecoUsuarioRegistrado.instancia.u.getId_autenticado(), this._tweetpropio.t.getId_publicacion(), this.getContenidoComentarioTF().getValue());
		// RECARGA
		VercomentariosUsuarioregistrado vcom = new VercomentariosUsuarioregistrado(this._tweetpropio);;
		layout.removeAll();
		layout.add(vcom);
		
	}
	
	
}