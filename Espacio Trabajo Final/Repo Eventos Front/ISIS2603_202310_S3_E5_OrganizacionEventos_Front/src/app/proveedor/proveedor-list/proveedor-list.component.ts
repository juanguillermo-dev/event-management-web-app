import { Component, OnInit } from '@angular/core';
import {ProveedorService } from '../proveedor.service';
import { ProveedorDetail } from '../proveedorDetail';

@Component({
  selector: 'app-proveedor-list',
  templateUrl: './proveedor-list.component.html',
  styleUrls: ['./proveedor-list.component.css']
})
export class ProveedorListComponent implements OnInit {

  proveedores:  Array<ProveedorDetail> = [];

  selectedProveedor!: ProveedorDetail;

  selected: boolean=false;

  onSelected(proveedor: ProveedorDetail): void {

    this.selected = true;

    this.selectedProveedor = proveedor;

    }
  constructor(private proveedorService:ProveedorService) { }

  getProveedores():void{
    this.proveedorService.getProveedores().subscribe((proveedores) => {
      this.proveedores = proveedores;
    }
  );
  }

  ngOnInit() {
    this.getProveedores();
  }

}
