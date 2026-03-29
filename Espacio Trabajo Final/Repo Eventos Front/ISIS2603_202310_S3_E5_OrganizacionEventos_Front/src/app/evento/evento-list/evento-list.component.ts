import { Component, OnInit } from '@angular/core';
import { Evento } from '../evento';
import { EventoService } from '../evento.service';
import { EventoDetail } from '../eventoDetail';

@Component({
  selector: 'app-evento-list',
  templateUrl: './evento-list.component.html',
  styleUrls: ['./evento-list.component.css']
})
export class EventoListComponent implements OnInit {

  eventos: Array<EventoDetail> = [];

  selected: boolean = false;
  selectedEvento!: EventoDetail;

  constructor(private eventoService: EventoService) { }

  getEventos() : void {
    this.eventoService.getEventos().subscribe((eventos) => {
      this.eventos = eventos;}
    );
  }

  onSelected(evento: EventoDetail): void {
    this.selected = true;
    this.selectedEvento = evento;
  }

  ngOnInit() {
    this.getEventos();
  }

}
