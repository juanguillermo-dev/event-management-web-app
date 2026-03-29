import { Proveedor } from "../proveedor/proveedor";
export class Comentario {
  id:number;
  nombreUsuario:string;
  titulo:string;
  descripcion:string;
  calificacion:number;

  constructor(id:number, nombreUsuario:string, titulo:string, descripcion:string, calificacion:number){
    this.id = id;
    this.nombreUsuario = nombreUsuario;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this. calificacion = calificacion;
  }
}
