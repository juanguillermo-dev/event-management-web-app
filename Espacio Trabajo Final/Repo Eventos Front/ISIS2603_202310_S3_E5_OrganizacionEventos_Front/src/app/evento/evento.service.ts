import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { environment } from 'src/environments/environment';
import { Observable } from 'rxjs';

import { EventoDetail } from './eventoDetail';

@Injectable({
  providedIn: 'root'
})
export class EventoService {

  private apiUrl: string = environment.baseUrl + "eventos";

  constructor(private http: HttpClient) { }

  getEventos(): Observable<EventoDetail[]> {
    return this.http.get<EventoDetail[]>(this.apiUrl);
  }

  getEvento(id: string): Observable<EventoDetail> {
    return this.http.get<EventoDetail>(this.apiUrl + "/" + id);
  }

}
