package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-usuario")
@JsModule("./views/vista-usuario.ts")
public class VistaUsuario extends LitTemplate {

    @Id("panelUsuario")
	private Element panelUsuario;

	public VistaUsuario() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getPanelUsuario() {
		return panelUsuario;
	}

	public void setPanelUsuario(Element panelUsuario) {
		this.panelUsuario = panelUsuario;
	}
	
}