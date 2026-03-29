import { Ubicacion } from "../ubicacion/ubicacion";
import { Usuario } from "../usuario/usuario";

export class Evento {

  id:number;
  nombre:string;
  estadoDeorganizacion:string;
  gastoAproximado:number;
  fecha:any;
  numInvitados:number;
  imagenURL:string;
  usuario:Usuario;
  ubicacion:Ubicacion;

  constructor(id:number, nombre:string, estadoDeorganizacion:string, gastoAproximado:number, fecha:Date, numInvitados:number, imagenURL:string, usuario:Usuario, ubicacion:Ubicacion){
    this.id = id;
    this.nombre = nombre;
    this.estadoDeorganizacion = estadoDeorganizacion;
    this.gastoAproximado = gastoAproximado;
    this.fecha = fecha;
    this.numInvitados = numInvitados;
    this.imagenURL = imagenURL;
    this.usuario = usuario;
    this.ubicacion = ubicacion;
  }


}
