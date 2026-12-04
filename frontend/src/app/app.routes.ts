import { Routes } from '@angular/router';
import { APP_NAME } from './app';
import { Home } from './home';
import { NotFound } from './not-found';

/** The app's routes, rendered into the <router-outlet /> of the shell in app.ts; the catch-all stays last. */
export const routes: Routes = [
  { path: '', component: Home, title: APP_NAME },
  { path: '**', component: NotFound, title: `Page not found - ${APP_NAME}` },
];
