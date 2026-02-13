import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-cerrarsesion')
export class VistaCerrarsesion extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
      `;
  }

  render() {
    return html`
<vaadin-vertical-layout theme="spacing" id="panelCerrarSesion" style="width: 100%; height: 100%; position:absolute;">
 <vaadin-horizontal-layout style="width: 100%; height: 20%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 45%;">
  <vaadin-vertical-layout theme="spacing" style="width: 10%; height: 100%;"></vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="align-items: center; width: 80%; height: 100%;">
   <label id="cerrarSesionL" style="font-size: 60px;">¿Deseas cerrar sesión?</label>
   <label style="font-size: 20px;">Puedes volver a iniciar sesión en cualquier momento</label>
   <vaadin-button id="cerrarSesionB" style="width: 20%; border-radius: 15px; color: white; background-color: #FF3B30; " tabindex="0">
     Cerrar sesión 
   </vaadin-button>
   <vaadin-button id="cancelarB " style="width: 20%; border-radius: 15px; color: black; background-color: white; border: 1px solid;" tabindex="0">
     Cancelar 
   </vaadin-button>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="width: 10%; height: 100%;"></vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 35%;"></vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
