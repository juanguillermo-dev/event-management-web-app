import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProveedorListComponent } from './proveedor-list/proveedor-list.component';
import { ProveedorDetailComponent } from './proveedorDetail/proveedorDetail.component';
import { RouterModule } from '@angular/router';
import {ProveedorRoutingModule } from './proveedor-routing.module';

@NgModule({
  imports: [
    CommonModule,
    RouterModule,
    ProveedorRoutingModule,
  ],
  exports:[ProveedorListComponent],
  declarations: [ProveedorListComponent,ProveedorDetailComponent]

})
export class ProveedorModule { }
