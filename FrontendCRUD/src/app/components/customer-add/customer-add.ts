import { Component, OnInit } from '@angular/core';
import { Customer } from '../../customer';
import { CustomerService } from '../../service/customer.service';

@Component({
  selector: 'app-customer-add',
  standalone: false,
  styleUrl: './customer-add.css',
  templateUrl: './customer-add.html',
})
export class CustomerAdd implements OnInit {
  id : number = 0;
  firstName: string='';
  lastName: string='';
  email: string='';

  constructor(private customerService :CustomerService){
  }

  ngOnInit(): void {
  }

  addCustomer(){
    let customer = new Customer(this.id, this.firstName, this.lastName, this.email)
     console.log(customer)
     this.customerService.createCustomer(customer).subscribe(
     res => console.log(res));
  }
}
