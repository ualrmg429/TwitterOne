package interfaz;


public class HashtagAdministrador_item extends Hashtag_item {

	public HashtagAdministrador _hashtagAdministrador;
	public VertweetsdeunhashtagAdministrador _vertweetsdeunhashtagAdministrador;

	public void VertweetsdeunhashtagAdministrador() {
		this._vertweetsdeunhashtagAdministrador = new VertweetsdeunhashtagAdministrador(this);
		this._hashtagAdministrador._verhashtagsAdministrador._administrador.getHueco().removeAll();
		this._hashtagAdministrador._verhashtagsAdministrador._administrador.getHueco().add(this._vertweetsdeunhashtagAdministrador);
	}
	public HashtagAdministrador_item(HashtagAdministrador _hashtagAdministrador, basededatos.Hashtag h) {
		super(_hashtagAdministrador, h);
		this._hashtagAdministrador = _hashtagAdministrador;
		
		this.getHashtagLayout().addClickListener(event -> VertweetsdeunhashtagAdministrador());

	}
}