package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VermuroUsuarioregistrado extends Vermuro {
	public Usuarioregistrado _usuarioregistrado;
	public Tweetajeno _tweetajeno;

	
	public VermuroUsuarioregistrado(Usuarioregistrado _usuarioregistrado) {
		super(_usuarioregistrado);
		this._usuarioregistrado = _usuarioregistrado;
		Tweetajeno(); // componente fijo
	}
	
	public void Tweetajeno() {
		this._tweetajeno = new Tweetajeno(this);
		this.getListaTweetsMuro().as(VerticalLayout.class).add(this._tweetajeno);
	}

}