package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class VertweetsdeunhashtagAdministrador extends Vertweetsdeunhashtag {
	public HashtagAdministrador_item _hashtagAdministrador;
	public TweetAdministrador _tweetAdministrador;

	public VertweetsdeunhashtagAdministrador(HashtagAdministrador_item hashtagAdministrador) {
		super(hashtagAdministrador);
		this._hashtagAdministrador = hashtagAdministrador;
		TweetAdministrador(); // componente fijo.
	}
	
	public void TweetAdministrador() {
		this._tweetAdministrador = new TweetAdministrador(this);
		this.getPanelTweetsHashtag().as(VerticalLayout.class).add(this._tweetAdministrador);
	}
}