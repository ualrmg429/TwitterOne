package interfaz;

import org.vaadin.twitterone.MainView;
import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iAdministrador;
import interfaz.Administrador.huecoAdministrador;

public class VerperfildeusuarioAdministrador extends Verperfil {
	/*
	private event _eliminarusuario;
	private Button _banearUsuarioPerfilB;
	*/
	public UsuarioAdministrador_item _usuarioAdministrador;
	public Banearusuario _banearusuario;
	public TweetAdministrador _tweetAdministrador;
	public TweetAdministrador_item _tweetAdministrador_item;
	public ComentarioAdministrador_item _comentarioAdministrador_item;
	public VermuroAdministrador _vermuroAdministrador;
	
	public VerperfildeusuarioAdministrador(UsuarioAdministrador_item _usuarioAdministrador) {
		super(_usuarioAdministrador);
		this._usuarioAdministrador = _usuarioAdministrador;
		
		TweetAdministrador(); // componente fijo
		this.getBanearUsuarioPerfilB().addClickListener(event -> Banearusuario());
		this.getVerPostsB().addClickListener(event -> VerpostAdministrador());
		this.getVerMeGustasB().addClickListener(event -> VermegustasAdministrador());
		this.getEliminarusuario().addClickListener(event -> Eliminarusuario());
	}
	public VerperfildeusuarioAdministrador(TweetAdministrador_item _tweetAdministrador_item) {
		super(_tweetAdministrador_item);
		this._tweetAdministrador_item = _tweetAdministrador_item;
		
		TweetAdministrador(); // componente fijo
		this.getBanearUsuarioPerfilB().addClickListener(event -> Banearusuario());
		this.getVerPostsB().addClickListener(event -> VerpostAdministrador());
		this.getVerMeGustasB().addClickListener(event -> VermegustasAdministrador());
		this.getEliminarusuario().addClickListener(event -> Eliminarusuario());

	}
	public VerperfildeusuarioAdministrador(ComentarioAdministrador_item _comentarioAdministrador_item) {
		super(_comentarioAdministrador_item);
		this._comentarioAdministrador_item = _comentarioAdministrador_item;
		
		TweetAdministrador(); // componente fijo
		this.getBanearUsuarioPerfilB().addClickListener(event -> Banearusuario());
		this.getVerPostsB().addClickListener(event -> VerpostAdministrador());
		this.getVerMeGustasB().addClickListener(event -> VermegustasAdministrador());
		this.getEliminarusuario().addClickListener(event -> Eliminarusuario());

	}

	public void TweetAdministrador() {
		this._tweetAdministrador = new TweetAdministrador(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetAdministrador);
	}

	public void VermegustasAdministrador() {
		this._tweetAdministrador = new TweetAdministrador(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetAdministrador);	}

	public void Eliminarusuario() {
		this._vermuroAdministrador = new VermuroAdministrador(this);
		huecoAdministrador.Hueco.removeAll();
		huecoAdministrador.Hueco.add(this._vermuroAdministrador);
		iAdministrador _iAdministrador = new BDPrincipal();
		_iAdministrador.eliminarUsuario(this.u.getId_autenticado());
	}

	public void Banearusuario() {
		this._banearusuario = new Banearusuario(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._banearusuario);

	}

	public void VerpostAdministrador() {
		this._tweetAdministrador = new TweetAdministrador(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetAdministrador);	}
	
	
}