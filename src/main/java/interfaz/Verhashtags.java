package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaVerhashtags;

public class Verhashtags extends VistaVerhashtags {
	// private Label _tendenciaL;
	public Invitado _invitado;
	public Administrador _administrador; // agregado para clase hija
	public Usuarioregistrado _usuarioregistrado; // agregado para clase hija
	public Hashtag _hashtag;
	
	public Verhashtags(Invitado _invitado) {
		this._invitado = _invitado;
		Hashtag(); // componente fijo
	}
	
	public Verhashtags(Administrador _administrador) {
		this._administrador = _administrador;
	}
	
	public Verhashtags(Usuarioregistrado _usuarioregistrado) {
		this._usuarioregistrado = _usuarioregistrado;
	}
	
	public void Hashtag() {
		this._hashtag = new Hashtag(this);
		this.getListaHashtagLayout().as(VerticalLayout.class).add(this._hashtag);
	}
	
	
	
}