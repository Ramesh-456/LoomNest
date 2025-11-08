import { Inject, inject, Injectable } from '@angular/core';
import { BASE_URL, PRODUCT_API } from '../token/token';
import { Api } from './api';

@Injectable({
  providedIn: 'root'
})
export class Product {

  apiService = inject(Api);

  constructor(@Inject(PRODUCT_API) private  productUrl : string,@Inject(BASE_URL) private baseUrl : string) { }

  getProducts() {
    return this.apiService.getRequest(`${this.baseUrl}/${this.productUrl}`);
  }

  getProductById(id: string) {
    return this.apiService.getRequest(`${this.baseUrl}/${this.productUrl}/${id}`);
  }
  
  createProduct(productData: any) {
    return this.apiService.postRequest(`${this.baseUrl}/${this.productUrl}`, productData);
  }

  updateProduct(id: string, productData: any) {
    return this.apiService.putRequest(`${this.baseUrl}/${this.productUrl}/${id}`, productData);
  }

  deleteProduct(id: string) {
    return this.apiService.deleteRequest(`${this.baseUrl}/${this.productUrl}/${id}`, {});
  }

  

}
