import { Component, Input, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ServicioDetail } from '../servicioDetail';
import { ServicioService } from '../servicio.service';

@Component({
  selector: 'app-servicioDetail',
  templateUrl: './servicioDetail.component.html',
  styleUrls: ['./servicioDetail.component.css']
})
export class ServicioDetailComponent implements OnInit {
  servicioId!: string;
  @Input() servicioDetail!: ServicioDetail;


  constructor(
    private route: ActivatedRoute,
    private servicioService: ServicioService
  ) { }

  getServicio() {
    this.servicioService.getServicio(this.servicioId).subscribe(servicio => {
      this.servicioDetail = servicio;
    });
  }



  ngOnInit() {
    this.servicioId = this.route.snapshot.paramMap.get('id')!;
    if (this.servicioId) {
      this.getServicio();
    }
  }
}
