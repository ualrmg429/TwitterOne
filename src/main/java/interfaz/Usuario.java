package interfaz;

import java.util.Vector;
import basededatos.BDPrincipal;
import basededatos.iInvitado;
import basededatos.iUsuarioregistrado;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaUsuario;

public class Usuario extends VistaUsuario {
	public Verusuarios _verusuarios;
	public Vector<Usuario_item> _item = new Vector<Usuario_item>();
	
	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Usuario(Verusuarios _verusuarios) {
		this._verusuarios = _verusuarios;
		
	   	basededatos.Usuario[] usuarios = _iInvitado.cargarUsuarios();
	   	
	   	for(int i = 0; i < usuarios.length; i++) {
	   		this.getPanelUsuario().as(VerticalLayout.class).add
	   		(new Usuario_item(this, _iUsuarioregistrado.obtenerUsuarioPorId(usuarios[i].getId_autenticado())));
	   	}
	}
	
	public Usuario(VerusuariosAdministrador _verusuariosAdministrador) {
		this._verusuarios = _verusuariosAdministrador;
	}
	
	public Usuario(VerusuariosUsuarioregistrado _verusuariosUsuarioregistrado) {
		this._verusuarios = _verusuariosUsuarioregistrado;
	}
}