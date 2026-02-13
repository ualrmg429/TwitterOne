package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-notificacin")
@JsModule("./views/vista-notificacin.ts")
public class VistaNotificacin extends LitTemplate {

    @Id("panel_notificacion")
	private Element panel_notificacion;

	public VistaNotificacin() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getPanel_notificacion() {
		return panel_notificacion;
	}

	public void setPanel_notificacion(Element panel_notificacion) {
		this.panel_notificacion = panel_notificacion;
	}

}