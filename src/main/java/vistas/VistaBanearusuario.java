package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-banearusuario")
@JsModule("./views/vista-banearusuario.ts")
public class VistaBanearusuario extends LitTemplate {

    @Id("nickBaneoL")
	private Label nickBaneoL;
	@Id("nombreBaneoL")
	private Label nombreBaneoL;
	@Id("indiqueBaneoL")
	private Label indiqueBaneoL;
	@Id("tiempoBaneoCH")
	private Select<Integer> tiempoBaneoCH;
	@Id("cancelarBaneoB")
	private Button cancelarBaneoB;
	@Id("confirmarBaneoB")
	private Button confirmarBaneoB;
	@Id("fotoPerfilI_Baneo")
	private Element fotoPerfilI_Baneo;

	public VistaBanearusuario() {
		tiempoBaneoCH.setLabel("Tiempo Baneo");
		tiempoBaneoCH.setItems(1, 3, 7, 14, 30, 90, -1);
		tiempoBaneoCH.setPlaceholder("Selecciona días");
		tiempoBaneoCH.setItemLabelGenerator(dias -> {
		    if (dias == -1) return "Permanente";
		    return dias + " día" + (dias > 1 ? "s" : "");
		});
		tiempoBaneoCH.setValue(7); //Para evitar que si no se selecciona quede a null y de error.
    }

	public Element getFotoPerfilI_Baneo() {
		return fotoPerfilI_Baneo;
	}

	public void setFotoPerfilI_Baneo(Element fotoPerfilI_Baneo) {
		this.fotoPerfilI_Baneo = fotoPerfilI_Baneo;
	}

	public Label getNickBaneoL() {
		return nickBaneoL;
	}

	public void setNickBaneoL(Label nickBaneoL) {
		this.nickBaneoL = nickBaneoL;
	}

	public Label getNombreBaneoL() {
		return nombreBaneoL;
	}

	public void setNombreBaneoL(Label nombreBaneoL) {
		this.nombreBaneoL = nombreBaneoL;
	}

	public Label getIndiqueBaneoL() {
		return indiqueBaneoL;
	}

	public void setIndiqueBaneoL(Label indiqueBaneoL) {
		this.indiqueBaneoL = indiqueBaneoL;
	}

	public Select<Integer> getTiempoBaneoCH() {
		return tiempoBaneoCH;
	}

	public void setTiempoBaneoCH(Select<Integer> tiempoBaneoCH) {
		this.tiempoBaneoCH = tiempoBaneoCH;
	}

	public Button getCancelarBaneoB() {
		return cancelarBaneoB;
	}

	public void setCancelarBaneoB(Button cancelarBaneoB) {
		this.cancelarBaneoB = cancelarBaneoB;
	}

	public Button getConfirmarBaneoB() {
		return confirmarBaneoB;
	}

	public void setConfirmarBaneoB(Button confirmarBaneoB) {
		this.confirmarBaneoB = confirmarBaneoB;
	}

	
	
}