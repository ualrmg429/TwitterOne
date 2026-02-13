import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';

@customElement('vista-recuperarcontrasea')
export class VistaRecuperarcontrasea extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 15%; justify-content: center;">
  <h1 id="recuperarContrasenaL" style="align-self: center;">Recuperar contraseña</h1>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout theme="spacing" style="height: 85%; width: 100%; align-items: center;">
  <vaadin-text-field label="Correo electrónico" id="correoRecuperarContTF" style="width: 50%;" type="text"></vaadin-text-field>
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; justify-content: center;">
   <vaadin-button id="haciaAtrasB_Recuperarcontrasea" style="width: 20%; align-self: center; border-radius: 15px; color: black; background-color: white; border: 1px solid;" tabindex="0">
    <iron-icon icon="lumo:arrow-left" slot="prefix"></iron-icon>Cancelar 
   </vaadin-button>
   <vaadin-button id="siguienteRecuperarContB" style="width: 20%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
    <iron-icon icon="lumo:arrow-right" slot="suffix"></iron-icon>Siguiente 
   </vaadin-button>
  </vaadin-horizontal-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" id="introducirNuevaContrasenaLayout" style="width: 100%; height: 100%;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
