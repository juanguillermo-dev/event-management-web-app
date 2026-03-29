import { Pipe, PipeTransform } from '@angular/core';
import { Paquete } from '../paquete';

@Pipe({
  name: 'filter',
  pure: false
})
export class FilterPipe implements PipeTransform {
  private counter = 0;
  transform(paquetes: Paquete[], searchTerm: string): Paquete[] {
    this.counter++;
    console.log('Filter pipeexecute count' + this.counter);
    if (!paquetes || !searchTerm) {
      return paquetes;
    }
    return paquetes.filter(paquete => paquete.nombre.toLowerCase().indexOf(searchTerm.toLowerCase()) !== -1);
  }
}
