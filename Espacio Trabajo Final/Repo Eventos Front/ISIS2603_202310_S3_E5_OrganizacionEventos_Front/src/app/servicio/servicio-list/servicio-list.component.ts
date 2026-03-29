import { Component, OnInit } from '@angular/core';
import { Servicio } from '../servicio';
import { ServicioService } from '../servicio.service';
import { ServicioDetail } from '../servicioDetail';

@Component({
  selector: 'app-servicio-list',
  templateUrl: './servicio-list.component.html',
  styleUrls: ['./servicio-list.component.css']
})
export class ServicioListComponent implements OnInit {

  servicios: Array<ServicioDetail> = [];
  selectedServicio: ServicioDetail | null = null;
  selected: boolean = false;
  selectedCategory: string = 'Todos';

  constructor(private servicioService: ServicioService) { }

  ngOnInit() {
    this.filtrarServicios(this.selectedCategory);
  }

  onSelected(servicio: ServicioDetail): void {
    this.selected = true;
    if (servicio instanceof ServicioDetail) {
      this.selectedServicio = servicio;
    }
  }

  toggleSelected(servicio: ServicioDetail): void {
    if (this.selectedServicio === servicio) {
      this.selected = false;
      this.selectedServicio = null;
    } else {
      this.selected = true;
      this.selectedServicio = servicio;
    }
  }

  filtrarServicios(tipo: string): void {
    this.selectedCategory = tipo;
    if (tipo === "Todos") {
      this.getTodosServicios();
    } else {
      this.getServicios(tipo);
    }
  }

  getServicios(tipo: string): void {
    this.servicioService.getServicios().subscribe((servicios) => {
      const resultado = servicios.filter(servicio => servicio.tipoServicio === tipo);
      this.servicios = resultado;
    });
  }

  getTodosServicios(): void {
    this.servicioService.getServicios().subscribe((servicios) => {
      this.servicios = servicios;
    });
  }
}
