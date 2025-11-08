import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, of } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class Api {
  http = inject(HttpClient);
  constructor() { }
  postRequest(url: string, body: any,options?: any) {
    return this.http.post(url, body,options).pipe(
      catchError((error) => {
        // Handle error here
        return this.handleError(error);
      }
    ));
  }

  getRequest(url: string,options?: any) {
    return this.http.get(url,options).pipe(
      catchError((error) => {
        // Handle error here
        return this.handleError(error);
      }
    ));
  }

  putRequest(url: string, body: any,options?: any) {
    return this.http.put(url, body,options).pipe(
      catchError((error) => {
        // Handle error here
        return this.handleError(error);
      }
    ));
  }

  deleteRequest(url: string,options?: any) {
    return this.http.delete(url,options).pipe(
      catchError((error) => {
        // Handle error here
        return this.handleError(error);
      }
    ));
  }

  handleError(error: any) {
    let errorMessage = '';
    if (error.error instanceof ErrorEvent) {
      // Client-side error
      errorMessage = `Error: ${error.error.message}`;
    } else {
      // Server-side error
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }
    return of({ error: true, message: errorMessage });
  }
}
