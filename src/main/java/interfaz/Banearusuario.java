package interfaz;

import org.vaadin.twitterone.AppConstants;
import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iAdministrador;
import basededatos.iUsuarioregistrado;
import interfaz.Administrador.huecoAdministrador;
import vistas.VistaBanearusuario;

public class Banearusuario extends VistaBanearusuario{
	
	/*
	private Label _nickBaneoL;
	private Label _nombreBaneoL;
	private Label _indiqueBaneoL;
	private CheckList _tiempoBaneoCH;
	private Button _cancelarBaneoB;
	private Button _confirmarBaneoB;
	private Imagen _fotoPerfilI_Baneo;
	*/
	public VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador;
	public UsuarioAdministrador_item _usuarioAdministrador;
	public iAdministrador _iAdministrador = new BDPrincipal();
	
	public Banearusuario(VerperfildeusuarioAdministrador _verperfildeusuarioAdministrador) {
		this._verperfildeusuarioAdministrador = _verperfildeusuarioAdministrador;
		basededatos.Usuario usbd = this._verperfildeusuarioAdministrador.u; 
		//base de datos
		int tiempoBaneo = usbd.getTiempoBaneo();
		this.getNombreBaneoL().setText("@" + usbd.getNombre_usuario());
		this.getNickBaneoL().setText(usbd.getNick());
		
		basededatos.Contenido fotoPerfil = usbd.getTiene_fPerfil();
		Image img = null;

		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			img = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			img = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		img.setWidth("auto");
		img.setHeight("100%");
    
		this.getFotoPerfilI_Baneo().as(VerticalLayout.class).add(img);
		
		if(tiempoBaneo > 0) {
			this.getIndiqueBaneoL().setText("¿Desea eliminar el tiempo de baneo de " + tiempoBaneo / 86400  + " días?");
			this.getTiempoBaneoCH().setVisible(false);
			this.getConfirmarBaneoB().setText("Eliminar baneo");
		}
		
		//componentes dinamicos
		this.getCancelarBaneoB().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getConfirmarBaneoB().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
			System.out.println(_verperfildeusuarioAdministrador.u.getId_autenticado());
			_iAdministrador.banear(_verperfildeusuarioAdministrador.u.getId_autenticado(), tiempoBaneo > 0 ? -2 : getTiempoBaneoCH().getValue() * 86400);
			//Aquí lo suyo sería que apareciese un mensaje informando que se ha realizado con éxito y además se vea el tiempo que tiene que estar baneado.
			//Si no, lo llevamos a otra página porque tanto cancelar como esta llevan al mismo
		});
	}
	
	public Banearusuario(UsuarioAdministrador_item _usuarioAdministrador) {
		this._usuarioAdministrador = _usuarioAdministrador;

		//base de datos
		basededatos.iUsuarioregistrado iUsuario = new basededatos.BDPrincipal();
		basededatos.Usuario usuarioRecargado = iUsuario.obtenerUsuarioPorId(_usuarioAdministrador.usu.getId_autenticado());

		int tiempoBaneo = usuarioRecargado.getTiempoBaneo();

		
		basededatos.Contenido fotoPerfil = usuarioRecargado.getTiene_fPerfil();
		Image imgPerfil = null;
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			imgPerfil = new Image(fotoPerfil.getUrl(), "Foto perfil");
		} else {
			imgPerfil = new Image(AppConstants.fPerfil, "Foto perfil");
		}
		imgPerfil.setWidth("auto");
		imgPerfil.setHeight("100%");
		this.getFotoPerfilI_Baneo().as(VerticalLayout.class).add(imgPerfil);
		
		this.getNombreBaneoL().setText(usuarioRecargado.getNombre_usuario());
		this.getNickBaneoL().setText(usuarioRecargado.getNick());
		if(tiempoBaneo > 0) {
			this.getIndiqueBaneoL().setText("¿Desea eliminar el tiempo de baneo de " + tiempoBaneo / 86400 + " días?");
			this.getTiempoBaneoCH().setVisible(false);
			this.getConfirmarBaneoB().setText("Eliminar baneo");
		}
		//componentes dinamicos
		this.getCancelarBaneoB().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getConfirmarBaneoB().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
			_iAdministrador.banear(usuarioRecargado.getId_autenticado(),  tiempoBaneo > 0 ? -2 : getTiempoBaneoCH().getValue() * 86400);
			//Aquí lo suyo sería que apareciese un mensaje informando que se ha realizado con éxito y además se vea el tiempo que tiene que estar baneado.
			//Si no, lo llevamos a otra página porque tanto cancelar como esta llevan al mismo
		});
	}
	
}