import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ComentarioListComponent } from './comentarioList/comentarioList.component';
import { ComentarioDetailComponent } from './comentarioDetail/comentarioDetail.component';


@NgModule({
  imports: [
    CommonModule
  ],
  declarations: [ComentarioListComponent, ComentarioDetailComponent],
  exports: [ComentarioListComponent]
})
export class ComentarioModule { }
