import { Component, signal } from '@angular/core';
import { TestBed } from '@angular/core/testing';
import { StatusBlock, ViewState } from './status-block';

@Component({
  imports: [StatusBlock],
  template: `
    <app-status-block [state]="state()" heading="Could not load the list" [detail]="detail()">
      @if (action()) {
        <button type="button">Try again</button>
      }
    </app-status-block>
  `,
})
class Host {
  readonly state = signal<ViewState>('error');
  readonly detail = signal('The server did not answer.');
  readonly action = signal(true);
}

async function render(state: ViewState, detail: string, action: boolean): Promise<HTMLElement> {
  const fixture = TestBed.createComponent(Host);
  fixture.componentInstance.state.set(state);
  fixture.componentInstance.detail.set(detail);
  fixture.componentInstance.action.set(action);
  await fixture.whenStable();
  return (fixture.nativeElement as HTMLElement).querySelector('app-status-block') as HTMLElement;
}

// The one status block (dark-factory #1078): every view that loads or submits data shows its loading, empty and error
// state through it, the state in words, an error announced at once.
describe('StatusBlock', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Host] }).compileComponents();
  });

  it('shows an error in words, announced at once, with its detail and the next step', async () => {
    const block = await render('error', 'The server did not answer.', true);
    expect(block.classList).toContain('app-status');
    expect(block.getAttribute('data-state')).toBe('error');
    expect(block.getAttribute('role')).toBe('alert');
    expect(block.querySelector('.app-status-title')?.textContent).toContain(
      'Could not load the list',
    );
    expect(block.querySelector('.app-status-text')?.textContent).toContain(
      'The server did not answer.',
    );
    expect(block.querySelector('.app-status-actions button')?.textContent).toContain('Try again');
  });

  it('announces loading and empty politely and leaves out a detail it was not given', async () => {
    for (const state of ['loading', 'empty'] as const) {
      const block = await render(state, '', false);
      expect(block.getAttribute('data-state')).toBe(state);
      expect(block.getAttribute('role')).toBe('status');
      expect(block.querySelector('.app-status-text')).toBeNull();
      expect(block.querySelector('.app-status-actions')?.children.length).toBe(0);
    }
  });
});
