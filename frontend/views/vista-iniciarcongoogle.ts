import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/progress-bar/src/vaadin-progress-bar.js';

@customElement('vista-iniciarcongoogle')
export class VistaIniciarcongoogle extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; align-items: center; position: absolute;">
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 40%; justify-content: center; align-items: flex-end;">
  <h1>Rediriengo a Google...</h1>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 60%; align-items: flex-start; justify-content: center;">
  <vaadin-progress-bar style="height: 8%; width: 60%; background: #e0e0e0; border-radius: 10px; box-shadow: inset 0 2px 4px rgba(0, 0, 0, 0.2);" indeterminate></vaadin-progress-bar>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
