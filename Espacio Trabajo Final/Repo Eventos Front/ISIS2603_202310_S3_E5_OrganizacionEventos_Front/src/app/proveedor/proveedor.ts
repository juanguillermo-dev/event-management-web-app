import { Comentario } from "../comentario/comentario";
export class Proveedor {
  id:number;
  nombre:string;
  descripcion:string;
  tipoProveedor:string;
  imagenUrl:string;
  comentarios:Array<Comentario>=[];

  constructor(id:number, nombre:string, descripcion:string, tipoProveedor:string, imagenUrl:string){
    this.id = id;
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.tipoProveedor = tipoProveedor;
    this.imagenUrl = imagenUrl;

  }
}

