import { Component, ElementRef, viewChild } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';

/** The project's name, rendered by the platform when the starter is fetched (dark-factory #742). */
export const APP_NAME = 'anvilcoderpetclinicaiup';

/**
 * The app shell (dark-factory #1078): the skip link, the header with the app's name and the logo slot (sized and
 * empty; the project's brand fills it), the main area every route renders into, the footer. src/styles.css styles its
 * classes on the theme's tokens; src/index.html shows the same parts as the first paint until this component starts.
 * Navigation, once the app has more than one page, goes into the header's bar after the brand:
 * <nav class="app-nav" aria-label="Main"> with routerLink and ariaCurrentWhenActive="page".
 */
@Component({
  selector: 'app-root',
  imports: [RouterLink, RouterOutlet],
  host: { class: 'app-shell' },
  template: `
    <a class="skip-link" href="#main" (click)="skipToContent($event)">Skip to content</a>
    <header class="app-header">
      <div class="app-bar">
        <a class="app-brand" routerLink="/">
          <span class="app-logo" aria-hidden="true"></span>
          <span class="app-name">{{ name }}</span>
        </a>
      </div>
    </header>
    <main #main id="main" class="app-main container stack" tabindex="-1">
      <router-outlet />
    </main>
    <footer class="app-footer">
      <div class="app-bar">
        <small>{{ name }}</small>
      </div>
    </footer>
  `,
})
export class App {
  protected readonly name = APP_NAME;
  private readonly main = viewChild.required<ElementRef<HTMLElement>>('main');

  /**
   * The skip link moves the focus itself: under <base href="/"> its href "#main" resolves to "/#main", and following it
   * would leave any route but the start page.
   */
  protected skipToContent(event: Event): void {
    event.preventDefault();
    this.main().nativeElement.focus();
  }
}
