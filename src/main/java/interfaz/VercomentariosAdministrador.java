package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VercomentariosAdministrador extends Vercomentarios {
	public TweetAdministrador_item _tweetAdministrador;
	public ComentarioAdministrador _comentarioAdministrador;

	public VercomentariosAdministrador(TweetAdministrador_item _tweetAdministrador) {
		super(_tweetAdministrador);
		this._tweetAdministrador = _tweetAdministrador;
		ComentarioAdministrador();
	}
	
	public void ComentarioAdministrador() {
		this._comentarioAdministrador = new ComentarioAdministrador(this);
		this.getListaComentariosLayout().as(VerticalLayout.class).add(this._comentarioAdministrador);
	}
	
	
}