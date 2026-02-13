package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class UsuarioAdministrador extends Usuario {
	public VerusuariosAdministrador _verusuariosAdministrador;
	public Vector<UsuarioAdministrador_item> _item = new Vector<UsuarioAdministrador_item>();
	
	public UsuarioAdministrador(VerusuariosAdministrador _verusuariosAdministrador) {
		super(_verusuariosAdministrador);
		this._verusuariosAdministrador = _verusuariosAdministrador;
		
		basededatos.Usuario[] usuarios = _iInvitado.cargarUsuarios();
		
		for(int i = 0; i < usuarios.length; i++) 
	   		this.getPanelUsuario().as(VerticalLayout.class).add
	   		(new UsuarioAdministrador_item(this, _iUsuarioregistrado.obtenerUsuarioPorId(usuarios[i].getId_autenticado())));
	   	}
	
}