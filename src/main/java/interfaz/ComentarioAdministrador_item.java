package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iAdministrador;
import interfaz.Administrador.huecoAdministrador;

public class ComentarioAdministrador_item extends Comentario_item {
	// private event _eliminarcomentario;
	public ComentarioAdministrador _comentarioAdministrador;

	public ComentarioAdministrador_item (ComentarioAdministrador _comentarioAdministrador, basededatos.Comentario com) {
		super(_comentarioAdministrador, com);
		this._comentarioAdministrador = _comentarioAdministrador;
		this.getFotoPerfil_Comentario().as(VerticalLayout.class).addClickListener(event ->{
			huecoAdministrador.Hueco.removeAll();
			huecoAdministrador.Hueco.add(new VerperfildeusuarioAdministrador(this));
			huecoAdministrador.Anterior = this._verperfil;
		});
		this.getEliminarcomentario().addClickListener(event -> Eliminarcomentario());
	}
	
	public void Eliminarcomentario() {
		this._comentarioAdministrador._item.remove(this);
		this.getComentario().as(VerticalLayout.class).removeAll();
		iAdministrador _iAdministrador = new BDPrincipal();
		_iAdministrador.eliminarComentario(this.com.getId_publicacion());
	}
}