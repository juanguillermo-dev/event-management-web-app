import { Evento } from './evento';
import { Servicio } from '../servicio/servicio';
import { Usuario } from '../usuario/usuario';
import { Ubicacion } from '../ubicacion/ubicacion';
import { Paquete } from '../paquete/paquete';

export class EventoDetail extends Evento {

  servicios: Array<Servicio> = [];
  paquetes: Array<Paquete> = [];

  constructor(
    id: number,
    nombre: string,
    estadoDeorganizacion: string,
    gastoAproximado: number,
    fecha: any,
    numInvitados: number,
    imagenURL: string,
    usuario: Usuario,
    ubicacion: Ubicacion,
    servicios: Array<Servicio>,
    paquetes: Array<Paquete>

  ) {
    super(id, nombre, estadoDeorganizacion, gastoAproximado, fecha, numInvitados, imagenURL, usuario, ubicacion);

    this.servicios = servicios;
    this.paquetes = paquetes;

  }
}
