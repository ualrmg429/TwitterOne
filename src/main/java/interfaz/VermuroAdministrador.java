package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VermuroAdministrador extends Vermuro {
	public Administrador _administrador;
	public TweetAdministrador _tweetAdministrador;
	public VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador;

	public VermuroAdministrador(Administrador _administrador) {
		super(_administrador);
		this._administrador = _administrador;
		TweetAdministrador(); // componente fijos
	}
	public VermuroAdministrador(VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador) {
		super(_verperfildeusuarioAdministrador);
		this._verperfildeusuarioAdministrador = _verperfildeusuarioAdministrador;
		TweetAdministrador(); // componente fijos
	}
	
	public void TweetAdministrador() {
		this._tweetAdministrador = new TweetAdministrador(this);
		this.getListaTweetsMuro().as(VerticalLayout.class).add(this._tweetAdministrador);
		
	}
	
}