import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { PaqueteListComponent } from './paquete-list/paquete-list.component';
import { PaqueteDetailComponent } from './paquete-detail/paquete-detail.component';


const routes: Routes = [{
 path: 'paquetes',
 children: [
   {
     path: 'list',
     component: PaqueteListComponent
   },
   {
     path: ':id',
     component: PaqueteDetailComponent
   },
 ]
}];

@NgModule({
 imports: [RouterModule.forChild(routes)],
 exports: [RouterModule]
})
export class PaqueteRoutingModule { }
