import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ServicioListComponent } from './servicio-list/servicio-list.component';
import { ServicioDetailComponent } from './servicioDetail/servicioDetail.component';
import { RouterModule } from '@angular/router';
import { ServicioRoutingModule } from './servicio-routing.module';

@NgModule({
  imports: [
    CommonModule,
    RouterModule,
    ServicioRoutingModule
  ],
  exports:[ServicioListComponent],
  declarations: [ServicioListComponent,ServicioDetailComponent]


})
export class ServicioModule { }
