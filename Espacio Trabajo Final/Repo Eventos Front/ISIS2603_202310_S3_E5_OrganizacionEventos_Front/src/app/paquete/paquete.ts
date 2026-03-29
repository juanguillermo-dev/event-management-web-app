
export class Paquete {
  id: number;
  nombre: string;
  imagenURL: string;
  precio: number;
  servicios: any;

  constructor(
    id: number,
   nombre: string,
   imagenURL: string,
   precio: number
  ) {
    this.id = id;
    this.nombre = nombre;
    this.imagenURL = imagenURL;
    this.precio = precio;
  }
 }
