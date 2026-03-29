import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PaqueteListComponent } from './paquete-list/paquete-list.component';
import { PaqueteDetailComponent } from './paquete-detail/paquete-detail.component';
import { RouterModule } from '@angular/router';
import {PaqueteRoutingModule } from './paquete-routing.module';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';


@NgModule({
  imports: [
    CommonModule,
    RouterModule,
    PaqueteRoutingModule,
    ReactiveFormsModule,
    FormsModule
  ],
  exports: [PaqueteListComponent],
  declarations: [PaqueteListComponent, PaqueteDetailComponent]
})
export class PaqueteModule { }
/* Archivo src/app/paquete/paquete.module.ts*/
