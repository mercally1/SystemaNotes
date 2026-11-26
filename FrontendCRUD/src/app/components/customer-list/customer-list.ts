import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Customer } from '../../customer';
import { CustomerService } from '../../service/customer.service';

@Component({
  selector: 'app-customer-list',
  standalone: false,
  styleUrl: './customer-list.css',
  templateUrl: './customer-list.html',
})
export class CustomerList implements OnInit {

  customers : Customer[]= []

  constructor(
    private customerService : CustomerService,
  ) {}

  ngOnInit(): void {
    this.listCustomers();
  }

  listCustomers(){
    this.customerService.getCustomerList().subscribe(
      data => {
        this.customers =data
        console.log(this.customers)
      }
    )
  }
}

