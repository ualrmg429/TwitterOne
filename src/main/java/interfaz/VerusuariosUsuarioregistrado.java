package interfaz;

import org.vaadin.twitterone.MainView;


public class VerusuariosUsuarioregistrado extends Verusuarios {
	

	public Usuarioregistrado _usuarioregistrado;
	public UsuarioUsuarioregistrado _usuarioUsuarioregistrado;

	public VerusuariosUsuarioregistrado(Usuarioregistrado _usuarioregistrado) {
		super(_usuarioregistrado);
		this._usuarioregistrado = _usuarioregistrado;
		UsuarioUsuarioregistrado(); // componente fijo
	}
	
	public void UsuarioUsuarioregistrado() {
		this._usuarioUsuarioregistrado = new UsuarioUsuarioregistrado(this);
		this.getListaUsuariosLayout().add(this._usuarioUsuarioregistrado);
	}
}