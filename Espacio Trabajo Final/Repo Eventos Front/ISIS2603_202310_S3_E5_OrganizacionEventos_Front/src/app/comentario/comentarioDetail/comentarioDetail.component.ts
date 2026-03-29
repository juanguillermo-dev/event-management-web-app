import { Component, Input,OnInit } from '@angular/core';
import { Comentario } from '../comentario';

@Component({
  selector: 'app-comentarioDetail',
  templateUrl: './comentarioDetail.component.html',
  styleUrls: ['./comentarioDetail.component.css']
})
export class ComentarioDetailComponent implements OnInit {

  @Input() comentarioDetail!: Comentario;

  constructor() { }

  ngOnInit() {
  }

}
