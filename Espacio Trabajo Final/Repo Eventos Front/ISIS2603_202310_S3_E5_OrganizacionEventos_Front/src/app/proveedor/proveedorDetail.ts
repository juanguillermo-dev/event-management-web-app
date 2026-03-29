import { Proveedor } from "./proveedor";
import { Servicio } from "../servicio/servicio";
import { Comentario } from "../comentario/comentario";

export class ProveedorDetail extends Proveedor{

  servicios: Array<Servicio>=[];
  comentarios: Array<Comentario>=[];

  constructor(
    id:number,
    nombre:string,
    descripcion:string,
    tipoProveedor:string,
    imagenUrl:string,
    servicios: Array<Servicio>,
    comentarios: Array<Comentario>
  )
  {
    super(id,nombre,descripcion,tipoProveedor,imagenUrl);

    this.servicios= servicios;
    this.comentarios= comentarios;

  }
}
