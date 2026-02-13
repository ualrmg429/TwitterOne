package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iAdministrador;
import interfaz.Administrador.huecoAdministrador;

public class TweetAdministrador_item extends Tweet_item {
	
	// private event _eliminartweet;
	public TweetAdministrador _tweetAdministrador;
	public VercomentariosAdministrador _vercomentariosAdministrador;
	public VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador;

	public TweetAdministrador_item(TweetAdministrador _tweetAdministrador, basededatos.Tweet t) {
		super(_tweetAdministrador, t);
		this._tweetAdministrador = _tweetAdministrador;
		this.getEliminartweet().setVisible(true);
		this.getComentarioVL().as(VerticalLayout.class).addClickListener(event -> VercomentariosAdministrador());
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> {
			this._verperfildeusuarioAdministrador = new VerperfildeusuarioAdministrador(this);
			huecoAdministrador.Hueco.removeAll();
			huecoAdministrador.Hueco.add(this._verperfildeusuarioAdministrador);
			huecoAdministrador.Anterior = this._verperfildeusuarioAdministrador;
		});
		this.getEliminartweet().addClickListener(event -> Eliminartweet());
	}

	public void Eliminartweet() {
		this._tweetAdministrador._item.remove(this);
		this.getTweet().as(VerticalLayout.class).removeAll();
		iAdministrador _iAdministrador = new BDPrincipal();
		_iAdministrador.eliminarTweet(this.t.getId_publicacion());
	}

	public void VercomentariosAdministrador() {
		this._vercomentariosAdministrador = new VercomentariosAdministrador(this);
		huecoAdministrador.Hueco.removeAll();
		huecoAdministrador.Hueco.add(this._vercomentariosAdministrador);
		huecoAdministrador.Anterior = this._vercomentariosAdministrador;
	}
}