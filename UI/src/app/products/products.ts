import { CommonModule } from '@angular/common';
import { Component, Inject } from '@angular/core';
import { Product } from '../service/Product';
import { WebSocketService } from '../service/web-socket';
import { BASE_URL, PRODUCT_API } from '../token/token';

@Component({
  selector: 'products',
  imports: [CommonModule],
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class Products {


  constructor(@Inject(PRODUCT_API) private  productUrl : string,@Inject(BASE_URL) private baseUrl : string,
private webSocketService:WebSocketService,private product :Product) { } 
  // productService = inject(Product);
  // productsList = httpResource<any[]>(()=> `${this.baseUrl}/${this.productUrl}` );
  ngOnInit(): void {
   
  }

  getMsg() {
    this.product.getProducts().subscribe(data=>{
      // console.log("Products Data from Service: ",data); 
    });
}
}
