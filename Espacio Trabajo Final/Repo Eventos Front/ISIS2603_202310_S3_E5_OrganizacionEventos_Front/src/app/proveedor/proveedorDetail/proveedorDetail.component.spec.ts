import { ComponentFixture, TestBed } from '@angular/core/testing'; // Importar desde la ubicación correcta
import { By } from '@angular/platform-browser'; // Importar desde la ubicación correcta
import { DebugElement } from '@angular/core'; // Importar desde la ubicación correcta
import { ProveedorDetailComponent } from './proveedorDetail.component'; // Importar desde la ubicación correcta
import { faker } from '@faker-js/faker';
import { ProveedorDetail } from '../proveedorDetail';
import { Servicio } from 'src/app/servicio/servicio';
import { ComentarioDetail } from 'src/app/comentario/comentarioDetail';
import { Proveedor } from '../proveedor';
describe('ProveedorDetailComponent', () => {
  let component: ProveedorDetailComponent;
  let fixture: ComponentFixture<ProveedorDetailComponent>;
  let debug: DebugElement;
  let comentariosSize: number;


  beforeEach(() => {
    fixture = TestBed.createComponent(ProveedorDetailComponent);
    component = fixture.componentInstance;
    comentariosSize=3;
    const servicios: Servicio[] = [];
    for (let i = 0; i < 3; i++) {
     const servicio = new Servicio(
       faker.datatype.number(),
       faker.lorem.sentence(),
       faker.lorem.sentence(),
       faker.datatype.number(),
       faker.lorem.sentence(),
       faker.image.imageUrl(),
     );
     servicios.push(servicio);
   }
   let comentarios = Array(comentariosSize);
    for (let i = 0; i < comentariosSize; i++) {
      comentarios[i] = new ComentarioDetail(
        faker.datatype.number(),
        faker.lorem.sentence(),
        faker.lorem.sentence(),
        faker.lorem.sentence(),
        faker.datatype.number()
      );
    }

   component.proveedorDetail= new ProveedorDetail(
     faker.datatype.number(),
         faker.lorem.sentence(),
         faker.lorem.sentence(),
         faker.lorem.sentence(),
         faker.image.imageUrl(),
         servicios,
         comentarios
   );

   fixture.detectChanges();
    debug = fixture.debugElement;
 });

 it('should have a p.h3.p-3 element with proveedorDetail.name', () => {
  const element: HTMLElement = debug.query(By.css('p.h3.p-3')).nativeElement;
  expect(element.textContent).toContain(component.proveedorDetail.nombre);
});
it('should have an img element with src= proveedorDetail.image', () => {
  expect(debug.query(By.css('img')).attributes['src']).toEqual(
    component.proveedorDetail.imagenUrl
  );
});
it('should have 3(Comentarios) <a> elements', () => {
  expect(debug.queryAll(By.css('dd.caption > a')).length == 3).toBeTrue();
});


it('should have an img element with alt= proveedorDetail.name', () => {
  expect(debug.query(By.css('img')).attributes['alt']).toEqual(
    component.proveedorDetail.nombre
  );
});
it('should have a routerLink=/comentarios/comentario.id for each comentario', () => {
  for (let i = 0; i < comentariosSize; i++) {
    expect(debug.queryAll(By.css('a'))[i].attributes['ng-reflect-router-link'])
    .toContain('/comentarios/' + component.proveedorDetail.comentarios[i].id);
  }
});

it('should have one dd tag for component.proveedorDetail.tipoProveedor', () => {
  const allDt : DebugElement[] = debug.queryAll(By.css('dt'));
  const node = allDt.find((value) => {
    return value.nativeElement.textContent == 'Tipo de proveedor';
  });
  expect(node?.nativeElement.nextSibling.textContent).toContain(component.proveedorDetail.tipoProveedor);
});

it('should have one dd tag for component.proveedorDetail.descripcion', () => {
  const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
  const node = allDt.find((value) => {
    return value.nativeElement.textContent == 'Descripción';
  });
  expect(node?.nativeElement.nextSibling.textContent).toContain(component.proveedorDetail.descripcion);
});
it('should have a tag with component.proveedorDetail.comentarios[i].nombreUsuario', () => {
  for (let i = 0; i < comentariosSize; i++) {
    const componentElement: HTMLElement = debug.queryAll(By.css('dd.caption > a'))[i].nativeElement;
    expect(componentElement.textContent).toContain(component.proveedorDetail.comentarios[i].nombreUsuario);
  }

});

});
