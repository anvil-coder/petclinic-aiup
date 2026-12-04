import { Component } from '@angular/core';
import { APP_NAME } from './app';

/** The start page at the route '' (dark-factory #1078): replace its content with the app's own, keeping one <h1>. */
@Component({
  selector: 'app-home',
  template: `
    <h1>{{ name }}</h1>
    <p>runs on Angular, served by Spring Boot.</p>
  `,
})
export class Home {
  protected readonly name = APP_NAME;
}
