import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { StatusBlock } from './status-block';

/** The page for an address no route matches (dark-factory #1078): the empty state of the status block, a way back. */
@Component({
  selector: 'app-not-found',
  imports: [RouterLink, StatusBlock],
  template: `
    <h1>Page not found</h1>
    <app-status-block
      state="empty"
      heading="Nothing lives at this address"
      detail="Check the address, or go back to the start page."
    >
      <a routerLink="/">Go to the start page</a>
    </app-status-block>
  `,
})
export class NotFound {}
