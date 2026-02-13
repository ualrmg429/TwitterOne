import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-hashtag_item')
export class VistaHashtag_item extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="border-radius: 15px; border: 1px solid gray; " hashtaglayout">
 <vaadin-horizontal-layout theme="spacing" style="flex-grow: 0; flex-shrink: 1; align-items: center; width: 100%; height: 100%;" id="hashtagLayout">
  <label id="hashtag" style="font-size: 30px; width: 5%; margin-left: var(--lumo-space-m);">#</label>
  <label id="titulo" style="font-size: 25px; flex-grow: 0; flex-shrink: 0; width: 80%;">TITULO_HASHTAG</label>
  <vaadin-horizontal-layout theme="spacing" style="width: 15%; height: 100%; justify-content: flex-end;">
   <label id="num_tweets" style="font-size: 20px; width: 100%; flex-shrink: 1; flex-grow: 0;">N tweets</label>
  </vaadin-horizontal-layout>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
