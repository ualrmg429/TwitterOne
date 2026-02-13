package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VerhashtagsUsuarioregistrado extends Verhashtags {
	public Usuarioregistrado _usuarioregistrado;
	public HashtagUsuarioregistrado _hashtagUsuarioregistrado;

	public VerhashtagsUsuarioregistrado(Usuarioregistrado _usuarioregistrado) {
		super(_usuarioregistrado);
		this._usuarioregistrado = _usuarioregistrado;
		HashtagUsuarioregistrado(); // componente fijo
	}
	
	public void HashtagUsuarioregistrado() {
		this._hashtagUsuarioregistrado = new HashtagUsuarioregistrado(this);
		this.getListaHashtagLayout().as(VerticalLayout.class).add(this._hashtagUsuarioregistrado);
	}
	
	
}