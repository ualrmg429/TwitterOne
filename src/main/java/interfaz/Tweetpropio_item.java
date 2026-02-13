package interfaz;

import org.vaadin.twitterone.MainView;
import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.Tweet;
import interfaz.Usuarioregistrado.huecoUsuarioRegistrado;

public class Tweetpropio_item extends Tweet_item {
	public Tweetpropio _tweetpropio;
	public Comentarioajeno _comentarioajeno;
	public VercomentariosUsuarioregistrado _vercomentariosUsuarioregistrado;
	public basededatos.Tweet t;
	
	public Tweetajeno _tweetajeno; // agregado para VercomentariosUsuarioregistrado()
	
	public Tweetpropio_item(Tweetpropio _tweetpropio, basededatos.Tweet t) {
		super(_tweetpropio, t);
		this._tweetpropio = _tweetpropio;
		this.t = t;
		this.getComentarioVL().as(VerticalLayout.class).addClickListener(event -> 
			VercomentariosUsuarioregistrado());
		
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> {
			VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
			this._verperfilpropio = new Verperfilpropio(this);
			layout.removeAll();
			layout.add(this._verperfilpropio);
			huecoUsuarioRegistrado.Anterior = this._verperfilajeno;
			
		});
		
	}
	
	public Tweetpropio_item(Tweetajeno _tweetajeno, basededatos.Tweet t) {
		super(_tweetajeno, t);
		this._tweetajeno = _tweetajeno;
		this.getComentarioVL().as(VerticalLayout.class).addClickListener(event -> 
			VercomentariosUsuarioregistrado());
	}

	public Tweetpropio_item(interfaz.Tweet tweet, basededatos.Tweet t) {
		super(tweet, t);
		this._tweet = tweet;
		this.t = t;
		this.getComentarioVL().as(VerticalLayout.class).addClickListener(event -> 
			VercomentariosUsuarioregistrado());
		
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> {
			VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
			this._verperfilpropio = new Verperfilpropio(this);
			layout.removeAll();
			layout.add(this._verperfilpropio);
			huecoUsuarioRegistrado.Anterior = this._verperfilajeno;
			
		});
	}

	public void VercomentariosUsuarioregistrado() {
		VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
		
		this._vercomentariosUsuarioregistrado = new VercomentariosUsuarioregistrado(this);
		layout.removeAll();
		layout.add(this._vercomentariosUsuarioregistrado);
		huecoUsuarioRegistrado.Anterior = this._vercomentariosUsuarioregistrado; // almacena el actual
	}
}