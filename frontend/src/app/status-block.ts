import { Component, input } from '@angular/core';

/** The states a view shows besides its content (dark-factory #1078, the frontend-design rule real-view-states). */
export type ViewState = 'loading' | 'empty' | 'error';

/**
 * The one status block for a view that is loading, empty or failed: a heading that says the state in words (never by
 * colour alone), an optional detail, and the next step as its projected content (a retry button, a link). An error is
 * announced at once (role alert), loading and empty politely (role status). src/styles.css styles .app-status.
 */
@Component({
  selector: 'app-status-block',
  host: {
    class: 'app-status',
    '[attr.data-state]': 'state()',
    '[attr.role]': "state() === 'error' ? 'alert' : 'status'",
  },
  template: `
    <p class="app-status-title">{{ heading() }}</p>
    @if (detail()) {
      <p class="app-status-text">{{ detail() }}</p>
    }
    <div class="app-status-actions"><ng-content /></div>
  `,
})
export class StatusBlock {
  readonly state = input.required<ViewState>();
  readonly heading = input.required<string>();
  readonly detail = input('');
}
