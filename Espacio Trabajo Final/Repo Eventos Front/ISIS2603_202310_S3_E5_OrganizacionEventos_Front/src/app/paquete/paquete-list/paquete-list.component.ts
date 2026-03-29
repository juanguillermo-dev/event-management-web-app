import { Component, OnInit } from '@angular/core';
import { NgModule } from '@angular/core';
import { Paquete } from '../paquete';
import { PaqueteService } from '../paquete.service';
import { FilterPipe } from '../pipes/filter.pipe';

@Component({
 selector: 'app-paquete-list',
 templateUrl: './paquete-list.component.html',
 styleUrls: ['./paquete-list.component.css']
})


export class PaqueteListComponent implements OnInit {

 paquetes: Array<Paquete> = [];

 paquetesMax: Array<Paquete> = [];
 paquetesMin: Array<Paquete> = [];
 paquetesFiltrados: Array<Paquete> = [];

 private _limMax!: number;
 private _limMin!: number;

 get limMax(): number {
  return this._limMax;
 }
 get limMin(): number {
  return this._limMin;
 }

 set limMax(value: number) {
  this._limMax = value;
  this.paquetesFiltrados = this.filtrarPaquetes(value);
 }
 set limMin(value: number) {
  this._limMin = value;
  this.paquetesFiltrados = this.filtrarPaquetes(this._limMax);
 }

 filtrarPaquetes(searchNumber: number) {
  if (searchNumber == null) {
    return this.paquetes
  } else {
    return this.paquetes.filter(paquete => (this._limMin <= paquete.precio) && (paquete.precio <= searchNumber));
  }



 }



 constructor(private paqueteService: PaqueteService) { }

 selectedPaquete!: Paquete;
 selected: Boolean = false;

 onSelected(paquete: Paquete): void {
  this.selected = true;
  this.selectedPaquete = paquete;
}


 getPaquetes(): void {
   this.paqueteService.getPaquetes().subscribe((paquetes) => {
     this.paquetes = paquetes;
   });
 }

 ngOnInit() {
   this.getPaquetes();
   this.paquetesFiltrados = this.paquetes;
 }

}
