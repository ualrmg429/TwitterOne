package interfaz;

import vistas.VistaEliminarcuenta;
import basededatos.iInvitado;
import basededatos.iUsuarioregistrado;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.BD_Administradores;

public class Eliminarcuenta extends VistaEliminarcuenta{
	
	/*
	private Label _nickEliminarCuentaL;
	private Label _nombreEliminarCuentaL;
	private Label _introduzcaContEliminarCuentaL;
	private TextField _passwordUsuarioEliminarCuentaTF;
	private Button _eliminarCuenta2B;
	private Button _cancelarEliminarCuentaB;
	private Imagen _fotoPerfilI_EliminarCuenta;
	*/
	public Editarperfil _editarperfil;
	private iInvitado _iInvitado = new BDPrincipal();
	private iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	private basededatos.Usuario usubd;
	
	public Eliminarcuenta(Editarperfil editarperfil) {
		_editarperfil = editarperfil;
		
		 this.usubd = this._iUsuarioregistrado.obtenerUsuarioPorId
				(this._editarperfil._verperfilpropio.u.getId_autenticado());
		
		basededatos.Contenido fotoPerfil = usubd.getTiene_fPerfil();
		Image img = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil
					, "Foto perfil");
		}
		
		img.setWidth("100%");
		img.setHeight("100%");
		this.getFotoPerfil().as(VerticalLayout.class).add(img);
	
		this.getNick().setText(this._editarperfil._verperfilpropio.u.getNick());
		this.getNombreUsuario().setText(this._editarperfil._verperfilpropio.u.getNombre_usuario());
		
		this.getCancelar().addClickListener(event -> {
			this._editarperfil._verperfilpropio._usuarioregistrado.MainView.removeAll();
			this._editarperfil._verperfilpropio._usuarioregistrado.MainView.add(this._editarperfil);
		});
		
		this.getEliminarCuenta().addClickListener(event -> {
			basededatos.iAdministrador adm = new BDPrincipal();
			adm.eliminarUsuario(usubd.getId_autenticado());
			this._editarperfil._verperfilpropio._usuarioregistrado.MainView.removeAll();
			Invitado inv = new Invitado(this._editarperfil._verperfilpropio._usuarioregistrado.MainView);
			this._editarperfil._verperfilpropio._usuarioregistrado.MainView.add(inv);
		});
		
	}
	
}