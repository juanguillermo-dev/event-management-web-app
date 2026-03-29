import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { environment } from 'src/environments/environment';
import { Observable } from 'rxjs';
import { ProveedorDetail } from './proveedorDetail';

@Injectable({
  providedIn: 'root'
})
export class ProveedorService {

  private apiUrl: string = environment.baseUrl +"proveedores" ;

  constructor(private http: HttpClient){ }

  getProveedores(): Observable<ProveedorDetail[]> {
    return this.http.get<ProveedorDetail[]>(this.apiUrl);
  }

  createProveedor(proveedor: ProveedorDetail): Observable<ProveedorDetail> {
    return this.http.post<ProveedorDetail>(this.apiUrl, proveedor);
  }

  getProveedor(id: string): Observable<ProveedorDetail> {
    return this.http.get<ProveedorDetail>(this.apiUrl + "/" + id);
  }

  createComentarioProveedor(idProveedor: number, idComentario: number): Observable<ProveedorDetail> {
    return this.http.post<ProveedorDetail>(this.apiUrl + "/" + idProveedor + "/comentarios/" + idComentario, null);
  }
}
