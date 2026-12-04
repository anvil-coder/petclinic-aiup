import { TestBed } from '@angular/core/testing';
import theme from '../../public/theme.css' with { loader: 'text' };
import index from '../index.html' with { loader: 'text' };
import styles from '../styles.css' with { loader: 'text' };
import { provideRouter, Router } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { App, APP_NAME } from './app';
import { routes } from './app.routes';

describe('App', () => {
  beforeEach(async () => {
    // provideRouter: the App is routed — the shell's <router-outlet /> and the brand's routerLink. Without a router in
    // the TestBed a routed App dies in dependency injection (NullInjectorError on RouterLink, journey 3031), and every
    // test here fails for a reason that is not its own.
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideRouter(routes)],
    }).compileComponents();
  });

  // The app shell (dark-factory #1078): skip link, header with the name and the logo slot, main, footer, in that order.
  it('renders the shell: the header with the name and an empty logo slot, the main area, the footer', async () => {
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();
    const shell = fixture.nativeElement as HTMLElement;
    expect(shell.classList).toContain('app-shell');
    expect(shell.querySelector('header.app-header .app-brand .app-name')?.textContent).toContain(
      APP_NAME,
    );
    expect(shell.querySelector('header.app-header .app-brand')?.getAttribute('href')).toBe('/');
    const logo = shell.querySelector('header.app-header .app-logo');
    expect(logo?.getAttribute('aria-hidden')).toBe('true');
    expect(logo?.childNodes.length).toBe(0);
    expect(shell.querySelector('main#main.app-main router-outlet')).not.toBeNull();
    expect(shell.querySelector('footer.app-footer')?.textContent).toContain(APP_NAME);
    const order = ['a.skip-link', 'header.app-header', 'main#main', 'footer.app-footer'].map((s) =>
      Array.from(shell.children).indexOf(shell.querySelector(s) as Element),
    );
    expect(order).toEqual([0, 1, 2, 3]);
  });

  it('moves the focus to the main area from the skip link and stays on the route', async () => {
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();
    const shell = fixture.nativeElement as HTMLElement;
    const click = new MouseEvent('click', { bubbles: true, cancelable: true });
    shell.querySelector('a.skip-link')?.dispatchEvent(click);
    expect(click.defaultPrevented).toBe(true);
    expect(document.activeElement).toBe(shell.querySelector('main#main'));
  });

  // The platform's theme (dark-factory #812): src/index.html links /theme.css, a static asset under public/, and the
  // shell renders every route inside main.container, so the first paint sits on the theme's scales. A shell that
  // drops the wrapper is the unstyled page the theme exists to prevent.
  it('renders the start page inside the theme container with the project name as its one heading', async () => {
    const fixture = TestBed.createComponent(App);
    await TestBed.inject(Router).navigateByUrl('/');
    await fixture.whenStable();
    const shell = fixture.nativeElement as HTMLElement;
    expect(shell.querySelectorAll('h1').length).toBe(1);
    expect(shell.querySelector('main.container h1')?.textContent).toContain(APP_NAME);
  });

  it('answers an address no route matches with the empty state and a way back', async () => {
    const harness = await RouterTestingHarness.create('/nowhere');
    const page = harness.routeNativeElement as HTMLElement;
    expect(page.querySelector('h1')?.textContent).toContain('Page not found');
    const status = page.querySelector('.app-status');
    expect(status?.getAttribute('data-state')).toBe('empty');
    expect(status?.getAttribute('role')).toBe('status');
    expect(status?.querySelector('.app-status-actions a')?.getAttribute('href')).toBe('/');
  });

  // The brand layer (dark-factory #1078): src/index.html links the platform's theme first and the project's brand
  // second; the build adds the app's own styles (src/styles.css) after both. The order is the cascade: the brand's
  // values over the theme's, the app's own rules over both.
  it('links the platform theme and then the brand in index.html', () => {
    const at = ['/theme.css', '/brand.css'].map((href) =>
      index.indexOf(`<link rel="stylesheet" href="${href}" />`),
    );
    expect(at[0]).toBeGreaterThan(0);
    expect(at[1]).toBeGreaterThan(at[0]);
    expect(index.indexOf('</head>')).toBeGreaterThan(at[1]);
  });

  // The logo slot (dark-factory #1078): the brand layer fills it later; until then it keeps its box and paints nothing,
  // since a filled square would be placeholder content. jsdom loads no global stylesheet, so the rules are read from
  // public/theme.css, which styles the shell, and from src/styles.css through the browser's CSS parser.
  it('keeps the logo slot sized and without any visible fill', () => {
    const sheet = document.createElement('style');
    sheet.textContent = theme + styles;
    document.head.appendChild(sheet);
    const rules = Array.from(sheet.sheet?.cssRules ?? []).filter(
      (rule): rule is CSSStyleRule =>
        rule instanceof CSSStyleRule && rule.selectorText.includes('app-logo'),
    );
    sheet.remove();
    const slot = rules.find((rule) => rule.selectorText === '.app-logo');
    expect(slot?.style.getPropertyValue('inline-size')).toBe('var(--theme-space-l)');
    expect(slot?.style.getPropertyValue('block-size')).toBe('var(--theme-space-l)');
    const painted = [
      'background',
      'background-color',
      'background-image',
      'border',
      'border-color',
      'border-style',
      'border-width',
      'outline',
      'box-shadow',
      'content',
      'opacity',
      'filter',
    ];
    for (const rule of rules) {
      expect(painted.filter((property) => rule.style.getPropertyValue(property) !== '')).toEqual(
        [],
      );
    }
  });
});
