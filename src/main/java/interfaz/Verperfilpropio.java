package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Verperfilpropio extends Verperfil { // extends cambiado manualmente por clase inexistente
	// private Button _editarPerfilB;
	public Usuarioregistrado _usuarioregistrado;
	public Editarperfil _editarperfil;
	public Tweetpropio _tweetpropio;
	public Tweetpropio_item _tweetpropio_item; // fallo en generación
	public Tweetajeno _tweetajeno;

	public Verperfilpropio(Usuarioregistrado _usuarioregistrado) {
		super(_usuarioregistrado);
		this._usuarioregistrado = _usuarioregistrado;
		this.getEditarPerfilB().setVisible(true);
		Tweetpropio(); // componente fijo
		this.getVerPostsB().addClickListener(event -> Verpostpropios());
		this.getVerMeGustasB().addClickListener(event -> Vermegustaspropios());
		this.getEditarPerfilB().addClickListener(event -> Editarperfil());
	}
	
	public Verperfilpropio(Tweetpropio_item _tweetpropio_item) {
		super(_tweetpropio_item);
		this._tweetpropio_item = _tweetpropio_item;
		this.getEditarPerfilB().setVisible(true);
		Tweetpropio(); // componente fijo
		this.getVerPostsB().addClickListener(event -> Verpostpropios());
		this.getVerMeGustasB().addClickListener(event -> Vermegustaspropios());
		this.getEditarPerfilB().addClickListener(event -> Editarperfil());
	}
	

	
	public void Vermegustaspropios() {
		this._vermegustas = true;
		
		this._tweetajeno = new Tweetajeno(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetajeno);
	}

	public void Verpostpropios() {
		this._vermegustas = false;
		
		this._tweetpropio = new Tweetpropio(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetpropio);
	}

	public void Tweetajeno() {
		this._tweetajeno = new Tweetajeno(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetajeno);
	}

	public void Tweetpropio() {
		this._tweetpropio = new Tweetpropio(this);
		this.getListaPostsLayout().as(VerticalLayout.class).removeAll();
		this.getListaPostsLayout().as(VerticalLayout.class).add(this._tweetpropio);
	}

	public void Editarperfil() {
		this._editarperfil = new Editarperfil(this);
		this._usuarioregistrado.MainView.removeAll();
		this._usuarioregistrado.MainView.add(this._editarperfil);
	}
	
	
}