package interfaz;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import interfaz.Usuarioregistrado.huecoUsuarioRegistrado;

// De nuevo, puesto manualmente
public class Comentarioajeno_item extends Comentario_item {
	// private event _darmegusta;
	public Comentarioajeno _comentarioajeno;
	boolean meGusta = false; 

	public Comentarioajeno_item (Comentarioajeno _comentarioajeno, basededatos.Comentario com) {
		super(_comentarioajeno, com);
		// Verificación explícita de me gusta (por ID)
		basededatos.Usuario[] usuarios = com.recibe_me_gusta_de.toArray();
		for (int i = 0; i < usuarios.length; i++) {
			basededatos.Usuario u = (basededatos.Usuario) usuarios[i];
			if (u.getId_autenticado() == huecoUsuarioRegistrado.instancia.u.getId_autenticado()) {
				meGusta = true;
				break;
			}
		}
		this.getMeGustaVL().as(VerticalLayout.class).addClickListener(event -> Darmegusta());
		this.getFotoPerfil_Comentario().as(VerticalLayout.class).addClickListener(event -> {
			VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
			this._verperfil = new Verperfil(this);
			layout.removeAll();
			layout.add(this._verperfil);
			huecoUsuarioRegistrado.Anterior = this._verperfil;
		});
		
		
		
		this.getMeGustaVL().as(VerticalLayout.class).removeAll();
		Image heartIcon = new Image("icons/meGusta" + (meGusta ? "Dado" : "") + ".svg", "Heart icon");
		heartIcon.setWidth("100%");
		this.getMeGustaVL().as(VerticalLayout.class).add(heartIcon);
	}
	
	public void Darmegusta() {
		huecoUsuarioRegistrado.instancia._iUsuarioregistrado.darMeGustaComentario(huecoUsuarioRegistrado.instancia.u.getId_autenticado(), com.getId_publicacion());
		meGusta = !meGusta; 
		this.getMeGustaVL().as(VerticalLayout.class).removeAll();
		Image heartIcon = new Image("icons/meGusta" + (meGusta ? "Dado" : "") + ".svg", "Heart icon");
		heartIcon.setWidth("100%");
		this.getMeGustaVL().as(VerticalLayout.class).add(heartIcon);
		this.getMeGustaComentarioL().setText(Integer.parseInt
				(this.getMeGustaComentarioL().getText()) + (meGusta ? + 1 : -1) + "");
	}
}