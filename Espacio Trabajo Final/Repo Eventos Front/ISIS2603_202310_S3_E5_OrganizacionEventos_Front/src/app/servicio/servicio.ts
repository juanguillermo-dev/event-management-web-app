export class Servicio {

  id:number;
  nombre: string ;
  tipoServicio:string ;
  precio:number ;
  descripcion: string ;
  imagenURL:string ;

  constructor(

    id:number,
    nombre: string,
    tipoServicio:string ,
    precio:number ,
    descripcion: string ,
    imagenURL:string ,
  ){
    this.id=id,
    this.nombre=nombre;
    this.tipoServicio= tipoServicio;
    this.precio=precio;
    this.descripcion=descripcion;
    this.imagenURL=imagenURL
  }
}
