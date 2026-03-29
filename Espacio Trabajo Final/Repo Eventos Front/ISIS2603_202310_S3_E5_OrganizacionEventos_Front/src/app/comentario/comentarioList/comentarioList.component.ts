import { Component, OnInit } from '@angular/core';
import { Comentario } from '../comentario';
import { ComentarioServiceService } from '../comentarioService.service';

@Component({
  selector: 'app-comentarioList',
  templateUrl: './comentarioList.component.html',
  styleUrls: ['./comentarioList.component.css']
})
export class ComentarioListComponent implements OnInit {
  comentarios: Array<Comentario> = [];
  selectedComentario!: Comentario;
  selected: boolean = false;

  constructor(private comentarioService: ComentarioServiceService) { }

  getComentarios():void{
    this.comentarioService.getComentarios().subscribe((comentarios) => {this.comentarios = comentarios;});
  }

  setupComentarios(idProv:string):void{
    let idProveedor: number = Number(idProv);
    this.selected = false;
    if (isNaN(idProveedor)){
      alert("Por favor ingrese un número");
    }
    else{
      this.comentarioService.setApiUrl(idProveedor);
      this.getComentarios();
      }
    }

    onSelectedComentario(comentario:Comentario){
      this.selectedComentario = comentario;
      this.selected = true;
    }

  ngOnInit() {
  }
}



