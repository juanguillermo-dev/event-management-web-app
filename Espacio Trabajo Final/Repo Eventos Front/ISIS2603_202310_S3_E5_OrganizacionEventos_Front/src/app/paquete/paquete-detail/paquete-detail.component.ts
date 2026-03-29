import { Component, Input, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Paquete } from '../paquete';
import { PaqueteDetail } from '../paquete-detail';
import { PaqueteService } from '../paquete.service';

@Component({
  selector: 'app-paquete-detail',
  templateUrl: './paquete-detail.component.html',
  styleUrls: ['./paquete-detail.component.css']
})
export class PaqueteDetailComponent implements OnInit {

  paqueteId!: string;
  @Input() paqueteDetail!: PaqueteDetail;

  constructor(
    private route: ActivatedRoute,
    private paqueteService: PaqueteService
  ) { }

  goBack(){

  }

  getPaquete(){
    this.paqueteService.getPaquete(this.paqueteId).subscribe(paquete=>{
      this.paqueteDetail = paquete;
    })
  }


  ngOnInit() {
    if(this.paqueteDetail === undefined){
      this.paqueteId = this.route.snapshot.paramMap.get('id')!
      if(this.paqueteId){
        this.getPaquete();
      }
    }

}
}















