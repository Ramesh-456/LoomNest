import { InjectionToken } from "@angular/core";

export const BASE_URL = new InjectionToken<string>('baseurl', {
  providedIn: 'root',
  factory: () => `http://localhost:8090`
});


export const PRODUCT_API = new InjectionToken<string>('productApi', {
  providedIn: 'root',
  factory: () => 'api/products'
});