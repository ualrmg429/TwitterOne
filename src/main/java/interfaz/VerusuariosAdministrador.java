package interfaz;

import org.vaadin.twitterone.MainView;

public class VerusuariosAdministrador extends Verusuarios {
	

	public Administrador _administrador;
	public UsuarioAdministrador _usuarioAdministrador;

	public VerusuariosAdministrador(Administrador _administrador) {
		super(_administrador);
		this._administrador = _administrador;
		UsuarioAdministrador(); // componente fijo
	}
	
	public void UsuarioAdministrador() {
		this._usuarioAdministrador = new UsuarioAdministrador(this);
		this.getListaUsuariosLayout().add(this._usuarioAdministrador);
	}
}