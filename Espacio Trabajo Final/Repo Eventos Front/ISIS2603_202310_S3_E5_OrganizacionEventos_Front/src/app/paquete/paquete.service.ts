import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { environment } from 'src/environments/environment';
import { Observable } from 'rxjs';
import { Paquete } from './paquete';
import { PaqueteDetail } from './paquete-detail';

@Injectable({
 providedIn: 'root'
})
export class PaqueteService {

 // esta linea de código comentada es en caso de que se quiera revisar el trabajo con la base de datos de prueba aislada
 // private apiUrl: string = "https://raw.githubusercontent.com/jgpuntogutierrez/imagenes-paquetes/main/dataPaquete.json";

 private apiUrl: string = environment.baseUrl +"paquetes" ;

 constructor(private http: HttpClient) { }

 getPaquete(id: string): Observable<PaqueteDetail> {
  return this.http.get<PaqueteDetail>(this.apiUrl + "/" + id);
}

 getPaquetes(): Observable<Paquete[]> {
   return this.http.get<Paquete[]>(this.apiUrl);
 }

}




