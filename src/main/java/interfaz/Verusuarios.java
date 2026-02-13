package interfaz;

import org.vaadin.twitterone.MainView;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaVerusuarios;

public class Verusuarios extends VistaVerusuarios{
	// private Label _listaUsuarioTituloL;
	public Invitado _invitado;
	public Usuario _usuario;

	// para sobrecargar (preguntar por correción)
	public Administrador _administrador;
	public Usuarioregistrado _usuarioregistrado;
	
	public Verusuarios(Invitado _invitado) {
		this._invitado = _invitado;
		Usuario(); // componente fijo
	}
	
	public Verusuarios(Administrador _administrador) {
		this._administrador = _administrador;
	}
	
	public Verusuarios(Usuarioregistrado _usuarioregistrado) {
		this._usuarioregistrado = _usuarioregistrado;
	}
	

	public void Usuario() {
		this._usuario = new Usuario(this);
		this.getListaUsuariosLayout().add(this._usuario);;
	}
}