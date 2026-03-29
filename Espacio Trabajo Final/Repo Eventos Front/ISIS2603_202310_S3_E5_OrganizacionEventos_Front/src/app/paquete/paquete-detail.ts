import { Servicio } from "../servicio/servicio";
import { Paquete } from "./paquete";

export class PaqueteDetail extends Paquete {

 servicios: Array<Servicio> = [];

 constructor(
  id: number,
   nombre: string,
   imagenURL: string,
   precio: number,
   servicios: Array<Servicio>
 ) {
   super(id, nombre, imagenURL, precio)
   this.servicios = servicios;
 }
}
