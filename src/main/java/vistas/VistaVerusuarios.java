package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-verusuarios")
@JsModule("./views/vista-verusuarios.ts")
public class VistaVerusuarios extends LitTemplate {

    @Id("listaUsuarioTituloL")
	private H1 listaUsuarioTituloL;
	@Id("listaUsuariosLayout")
	private HorizontalLayout listaUsuariosLayout;

	public VistaVerusuarios() {
        // You can initialise any data required for the connected UI components here.
    }

	public H1 getListaUsuarioTituloL() {
		return listaUsuarioTituloL;
	}

	public void setListaUsuarioTituloL(H1 listaUsuarioTituloL) {
		this.listaUsuarioTituloL = listaUsuarioTituloL;
	}

	public HorizontalLayout getListaUsuariosLayout() {
		return listaUsuariosLayout;
	}

	public void setListaUsuariosLayout(HorizontalLayout listaUsuariosLayout) {
		this.listaUsuariosLayout = listaUsuariosLayout;
	}
	
	

}