import { Component, Input, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ProveedorDetail } from '../proveedorDetail';
import { ProveedorService } from '../proveedor.service';
@Component({
  selector: 'app-proveedorDetail',
  templateUrl: './proveedorDetail.component.html',
  styleUrls: ['./proveedorDetail.component.css']
})
export class ProveedorDetailComponent implements OnInit {
  proveedorId!: string;
  @Input() proveedorDetail: ProveedorDetail = new ProveedorDetail(0, '', '', '', '', [], []);

  constructor(
    private route: ActivatedRoute,
    private proveedorService: ProveedorService
  ) {}

  calcularPromedioCalificaciones(): number {
    const calificaciones = this.proveedorDetail.comentarios.map(comentario => comentario.calificacion);

    let promedioCalificaciones = 0;
    if (calificaciones.length > 0) {
      const totalCalificaciones = calificaciones.reduce((total, calificacion) => total + calificacion, 0);
      promedioCalificaciones = totalCalificaciones / calificaciones.length;
    }

    return promedioCalificaciones;
  }

  getStarsArray(valor: number): number[] {
    const roundedValor = Math.round(valor); // Redondear el promedio de calificaciones
    return Array(roundedValor).fill(0);
  }

  getProveedor() {
    this.proveedorService.getProveedor(this.proveedorId).subscribe(proveedor => {
      this.proveedorDetail = proveedor;
    });
  }

  ngOnInit() {
    this.proveedorId = this.route.snapshot.paramMap.get('id')!;
    if (this.proveedorId) {
      this.getProveedor();
    }
  }
}
