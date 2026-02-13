package interfaz;

import java.util.Vector;
import basededatos.BDPrincipal;
import basededatos.iUsuarioregistrado;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class UsuarioUsuarioregistrado extends Usuario {
	public VerusuariosUsuarioregistrado _verusuariosUsuarioregistrado;
	public Vector<UsuarioUsuarioregistrado_item> _item = new Vector<UsuarioUsuarioregistrado_item>();
	
	public UsuarioUsuarioregistrado(VerusuariosUsuarioregistrado _verusuariosUsuarioregistrado) {
		super(_verusuariosUsuarioregistrado);
		
		iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
		this._verusuariosUsuarioregistrado = _verusuariosUsuarioregistrado;
		
		basededatos.Usuario[] usuarios = _iUsuarioregistrado.cargarUsuariosRegistrado
				(this._verusuariosUsuarioregistrado._usuarioregistrado.u.getId_autenticado());
		
		for(int i = 0; i < usuarios.length; i++) {
	   		this.getPanelUsuario().as(VerticalLayout.class).add
	   		(new UsuarioUsuarioregistrado_item(this, _iUsuarioregistrado.obtenerUsuarioPorId(usuarios[i].getId_autenticado())));
	   	}
		
	}
}