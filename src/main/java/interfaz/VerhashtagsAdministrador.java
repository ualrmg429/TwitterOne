package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VerhashtagsAdministrador extends Verhashtags {
	public Administrador _administrador;
	public HashtagAdministrador _hashtagAdministrador;

	public VerhashtagsAdministrador(Administrador _administrador) {
		super(_administrador);
		this._administrador = _administrador;
		HashtagAdministrador();
	}
	
	public void HashtagAdministrador() {
		this._hashtagAdministrador = new HashtagAdministrador(this);
		this.getListaHashtagLayout().as(VerticalLayout.class).add(this._hashtagAdministrador);
	}
	
}