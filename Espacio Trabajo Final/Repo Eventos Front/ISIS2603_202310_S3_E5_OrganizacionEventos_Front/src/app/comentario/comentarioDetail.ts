import { Comentario } from "./comentario";

export class ComentarioDetail extends Comentario {
    constructor(
         id: number,
         nombre: string,
         titulo: string,
         descripcion: string,
        calificacion: number)
        {
            super(id, nombre, titulo, descripcion, calificacion);
        }

}
