import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { environment } from 'src/environments/environment';
import { Observable, catchError, throwError } from 'rxjs';

import { ServicioDetail } from './servicioDetail';

@Injectable({
  providedIn: 'root'
})
export class ServicioService {

  private apiUrl: string = environment.baseUrl +"servicios" ;

  constructor(private http: HttpClient){ }

  getServicios(): Observable<ServicioDetail[]> {
    return this.http.get<ServicioDetail[]>(this.apiUrl);
  }

  getServicio(id: string): Observable<ServicioDetail> {
    return this.http.get<ServicioDetail>(this.apiUrl + "/" + id);
  }
}

