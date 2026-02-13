import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-notificacin_item')
export class VistaNotificacin_item extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="border-radius: 15px; border: 1px solid gray; align-items: stretch;">
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 100%; flex-grow: 0; flex-shrink: 1; align-self: stretch; align-items: center;">
  <vaadin-vertical-layout id="fotoPerfil" style="width: 10%; align-self: center; height: 100%; flex-grow: 0; flex-shrink: 1;"></vaadin-vertical-layout>
  <label id="nombre_usuario" style="align-self: center; flex-shrink: 1; flex-grow: 0;">@nombre_usuario</label>
  <label id="informacion" style="flex-grow: 1;">compartió tu tweet</label>
  <label id="fecha" style="flex-grow: 0; margin: var(--lumo-space-m);">día/mes/año</label>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
