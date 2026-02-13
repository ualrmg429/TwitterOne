import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-editarperfil')
export class VistaEditarperfil extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; position:absolute;">
 <vaadin-vertical-layout theme="spacing" style="flex-grow: 0; flex-shrink: 0; align-self: stretch; height: 5%;">
  <vaadin-vertical-layout theme="spacing" style="align-self: stretch; width: 100%; height: 400%; flex-grow: 0; flex-shrink: 0;" id="fotoFondoI"></vaadin-vertical-layout>
 </vaadin-vertical-layout>
 <vaadin-horizontal-layout theme="spacing" style="flex-grow: 1; flex-shrink: 0; width: 100%; height: 90%;">
  <vaadin-vertical-layout theme="spacing" style="width: 25%; align-self: flex-end; align-items: center; height: 95%;">
   <vaadin-vertical-layout theme="spacing" style="align-self: center; width: 50%;" id="fotoPerfil"></vaadin-vertical-layout>
   <vaadin-vertical-layout theme="spacing" style="flex-grow: 1;"></vaadin-vertical-layout>
   <vaadin-button id="eliminarCuentaB" style="margin: var(--lumo-space-l);  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 12px;
  padding: 8px 16px;
  font-weight: bold;
  transition: background-color 0.3s ease;" tabindex="0">
     Eliminar cuenta 
   </vaadin-button>
   <vaadin-button id="cancelarGuardado" style="width: 80%;  background-color: white;
  color: black;
  border: 2px solid #ccc;
  border-radius: 12px;
  padding: 8px 16px;
  font-weight: bold;
  transition: background-color 0.3s ease;" tabindex="0">
    Cancelar
   </vaadin-button>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="width: 20%; flex-grow: 0; flex-shrink: 1; justify-content: flex-end; align-self: center; align-items: flex-start;">
   <label id="nombreL" style="margin: var(--lumo-space-m); margin-top: var(--lumo-space-xl); margin-bottom: var(--lumo-space-xs);">Nombre:</label>
   <label id="usuarioL" style="margin: var(--lumo-space-m); margin-bottom: var(--lumo-space-s); margin-top: var(--lumo-space-s);">Usuario:</label>
   <label id="descripcionL" style="margin: var(--lumo-space-m); margin-top: var(--lumo-space-xs); margin-bottom: var(--lumo-space-xl);">Descripción:</label>
   <label id="fotoPerfilL" style="margin: var(--lumo-space-m); margin-top: var(--lumo-space-xs); margin-bottom: var(--lumo-space-s);">Foto de perfil:</label>
   <label id="fotoFondoL" style="margin: var(--lumo-space-m); margin-bottom: var(--lumo-space-xl);">Fondo:</label>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="width: 55%; flex-grow: 0; flex-shrink: 1; align-self: stretch; justify-content: center;">
   <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 7%;"></vaadin-vertical-layout>
   <vaadin-text-field id="nombreTF" style="width: 60%;" type="text"></vaadin-text-field>
   <vaadin-text-field style="width: 60%;" type="text" id="usuarioTF"></vaadin-text-field>
   <vaadin-text-area id="descripcionTA" style="width: 60%;"></vaadin-text-area>
   <vaadin-text-field style="width: 60%;" type="text" id="fotoPerfilTF"></vaadin-text-field>
   <vaadin-text-field style="width: 60%;" type="text" id="fotoFondoTF"></vaadin-text-field>
   <vaadin-button id="guardarB" style="width: 30%; margin-bottom: var(--lumo-space-xs); background-color: #3498db;
  color: white;
  border: none;
  border-radius: 12px;
  padding: 8px 16px;
  font-weight: bold;
  transition: background-color 0.3s ease;" tabindex="0">
     Guardar 
   </vaadin-button>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
