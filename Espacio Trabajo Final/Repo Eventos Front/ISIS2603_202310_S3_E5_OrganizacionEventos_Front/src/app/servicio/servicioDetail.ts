import { Servicio } from "./servicio";
import { Proveedor } from "../proveedor/proveedor";

export class ServicioDetail extends Servicio{

  proveedores: Array<Proveedor>=[];

  constructor(
    id:number,
    nombre: string,
    tipoServicio:string ,
    precio:number ,
    descripcion: string ,
    imagenURL:string,
    proveedores: Array<Proveedor>
  )
  {
    super(id,nombre,tipoServicio,precio,descripcion,imagenURL);

    this.proveedores= proveedores;

  }
}
