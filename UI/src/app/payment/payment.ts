import { Component, Inject, inject, OnInit } from '@angular/core';
import { Api } from '../service/api';
import { BASE_URL } from '../token/token';
declare var Razorpay: any;
@Component({
  selector: 'payment',
  imports: [],
  templateUrl: './payment.html',
  styleUrl: './payment.css',
})
export class Payment implements OnInit {
  api = inject(Api)
  
  constructor(@Inject(BASE_URL) public baseUrl: string) { }
ngOnInit(): void {
 
}
payNowApi(){
this.api.postRequest(`${this.baseUrl}/api/orders/create-order?amount=700&currency=INR`, {}).subscribe((order :any)=>{
    console.log(order );
     const RozarpayOptions = {
      description: 'Sample Razorpay demo',
      currency: order.currency,
      amount: order.amount,
      name: 'Sai',
      order_id: order.id,
      key: 'rzp_test_RdGpt8q2Dy0hkE',
      image: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSYkU5Iq9OcxS1Lo8ZFkb9F9PfVoN9pz7SqZw&s',
      prefill: {
        name: 'sai kumar',
        email: 'sai@gmail.com',
        phone: '9898989898'
      },
        handler: function (response:any) {
          console.log(order);
                        alert("Payment Successful! Payment ID: " + response.razorpay_payment_id);
    },
      theme: {
        color: '#6466e3'
      },
      modal: {
        ondismiss:  () => {
         
          console.log('dismissed',order)
        }
      }
    }

   

    Razorpay.open(RozarpayOptions)
 })
}
payNow() {
    const RozarpayOptions = {
      description: 'Sample Razorpay demo',
      currency: 'INR',
      amount: 100000,
      name: 'Sai',
      key: 'rzp_test_RdGpt8q2Dy0hkE',
      image: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSYkU5Iq9OcxS1Lo8ZFkb9F9PfVoN9pz7SqZw&s',
      prefill: {
        name: 'sai kumar',
        email: 'sai@gmail.com',
        phone: '9898989898'
      },
      theme: {
        color: '#6466e3'
      },
      modal: {
        ondismiss:  () => {
          console.log('dismissed')
        }
      }
    }

    const successCallback = (paymentid: any) => {
      console.log(paymentid);
    }

    const failureCallback = (e: any) => {
      console.log(e);
    }

    Razorpay.open(RozarpayOptions,successCallback, failureCallback)
  }
}
