package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class HashtagUsuarioregistrado_item extends Hashtag_item {
	public HashtagUsuarioregistrado _hashtagUsuarioregistrado;
	public VertweetsdeunhashtagUsuarioregistrado _vertweetsdeunhashtagUsuarioregistrado;

	
	public HashtagUsuarioregistrado_item(HashtagUsuarioregistrado _hashtagUsuarioregistrado, basededatos.Hashtag h) {
		super(_hashtagUsuarioregistrado, h);
		this._hashtagUsuarioregistrado =  _hashtagUsuarioregistrado;
		
		// componentes dinámicos
		this.getHashtagLayout().addClickListener(event -> VertweetsdeunhashtagUsuarioregistrado());
	}
	
	public void VertweetsdeunhashtagUsuarioregistrado() {
		this._vertweetsdeunhashtagUsuarioregistrado = new VertweetsdeunhashtagUsuarioregistrado(this);
		this._hashtagUsuarioregistrado._verhashtagsUsuarioregistrado._usuarioregistrado.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this._hashtagUsuarioregistrado._verhashtagsUsuarioregistrado._usuarioregistrado.getOtroCasoLayout().
			as(VerticalLayout.class).add(this._vertweetsdeunhashtagUsuarioregistrado);
	}
}