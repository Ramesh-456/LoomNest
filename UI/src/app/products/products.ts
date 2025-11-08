import { CommonModule } from '@angular/common';
import { httpResource } from '@angular/common/http';
import { Component, Inject } from '@angular/core';
import { BASE_URL, PRODUCT_API } from '../token/token';

@Component({
  selector: 'products',
  imports: [CommonModule],
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class Products {

  constructor(@Inject(PRODUCT_API) private  productUrl : string,@Inject(BASE_URL) private baseUrl : string) { } 
  // productService = inject(Product);
  productsList = httpResource<any[]>(()=> `${this.baseUrl}/${this.productUrl}` );
}
