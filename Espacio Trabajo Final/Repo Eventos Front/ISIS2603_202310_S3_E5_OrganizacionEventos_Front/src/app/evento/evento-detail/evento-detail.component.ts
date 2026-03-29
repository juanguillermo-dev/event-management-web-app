import { Component, Input, OnInit } from '@angular/core';
import { EventoDetail } from '../eventoDetail';
import { ActivatedRoute } from '@angular/router';
import { EventoService } from '../evento.service';

import {ViewChild, ElementRef, AfterViewInit } from '@angular/core';


@Component({
  selector: 'app-evento-detail',
  templateUrl: './evento-detail.component.html',
  styleUrls: ['./evento-detail.component.css']
})
export class EventoDetailComponent implements OnInit, AfterViewInit {

  eventoId!: string;
  @Input() eventoDetail!:EventoDetail;
  latitud!: number;
  longitud!: number;
  linkmap!:string;

  constructor(
    private route: ActivatedRoute,
    private eventoService: EventoService) { }

    getEvento(){
      this.eventoService.getEvento(this.eventoId).subscribe(evento=>{
        this.eventoDetail = evento;
        this.latitud = evento.ubicacion.latitud;
        this.longitud = evento.ubicacion.longitud
        this.linkmap = "https://maps.google.com/maps?q="+this.latitud+","+this.longitud+"&output=embed"
        console.log(this.linkmap)
      })
    }

    ngOnInit() {

      if(this.eventoDetail === undefined){
        this.eventoId = this.route.snapshot.paramMap.get('id')!
        if(this.eventoId){
          this.getEvento();
        }
      }
    }

    @ViewChild('mapaIframe', { static: false }) mapaIframe!: ElementRef;
    ngAfterViewInit(): void {
      const iframe = this.mapaIframe.nativeElement;
      iframe.src = this.linkmap;
    }

}
