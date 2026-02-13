import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-eliminarcuenta')
export class VistaEliminarcuenta extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%;position:absolute;">
 <vaadin-horizontal-layout style="width: 100%; height: 15%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="height: 60%; align-self: stretch;">
  <vaadin-vertical-layout theme="spacing" style="width: 20%; height: 100%;"></vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="flex-grow: 0; width: 60%; height: 100%; align-items: center; border-radius:15px; border: 1px solid gray;">
   <vaadin-vertical-layout theme="spacing" style="align-self: center; width: 12%;" id="fotoPerfil"></vaadin-vertical-layout>
   <label id="nick">Nick de usuario </label>
   <label id="nombreUsuario">@nombre_usuario</label>
   <label id="mensajeIntroducir">Introduzca su contraseña para eliminar la cuenta</label>
   <vaadin-horizontal-layout theme="spacing">
    <label id="contrasena" style="margin-top: var(--lumo-space-xs);">Contraseña:</label>
    <vaadin-text-field id="contrasenaTF" type="text"></vaadin-text-field>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing">
    <vaadin-button id="cancelar" tabindex="0" style="border-radius: 15px; color: black; background-color: white; border: 1px solid;">
      Cancelar 
    </vaadin-button>
    <vaadin-button id="eliminarCuenta" tabindex="0" style="border-radius: 15px; color: white; background-color: #FF3B30; ">
      Eliminar cuenta 
    </vaadin-button>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="width: 20%; height: 100%;"></vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 25%;"></vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
