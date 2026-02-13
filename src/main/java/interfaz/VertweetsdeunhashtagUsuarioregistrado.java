package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VertweetsdeunhashtagUsuarioregistrado extends Vertweetsdeunhashtag {
	public HashtagUsuarioregistrado_item _hashtagUsuarioregistrado;
	public Tweetajeno _tweetajeno;

	public VertweetsdeunhashtagUsuarioregistrado(HashtagUsuarioregistrado_item hashtagUsuarioregistrado) {
		super(hashtagUsuarioregistrado);
		this._hashtagUsuarioregistrado = hashtagUsuarioregistrado; 
		Tweet();
	}
	
	public void Tweetajeno() {
		this.getPanelTweetsHashtag().as(VerticalLayout.class).removeAll();
		this._tweetajeno = new Tweetajeno(this);
		this.getPanelTweetsHashtag().as(VerticalLayout.class).add(this._tweetajeno);
	}
	
}