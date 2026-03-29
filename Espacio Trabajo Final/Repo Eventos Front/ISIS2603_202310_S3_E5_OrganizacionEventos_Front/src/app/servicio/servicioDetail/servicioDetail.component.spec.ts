/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';

import { ServicioDetailComponent } from './servicioDetail.component';
import { Proveedor } from 'src/app/proveedor/proveedor';
import { ServicioDetail } from '../servicioDetail';

describe('ServicioDetailComponent', () => {
  let component: ServicioDetailComponent;
  let fixture: ComponentFixture<ServicioDetailComponent>;
  let debug: DebugElement;


  beforeEach(() => {
    fixture = TestBed.createComponent(ServicioDetailComponent);
    component = fixture.componentInstance;
   


  const proveedores: Proveedor[] = [];
   for (let i = 0; i < 3; i++) {
    const proveedor = new Proveedor (
      faker.datatype.number(),
      faker.lorem.sentence(),
      faker.lorem.sentence(),
      faker.lorem.sentence(),
      faker.image.imageUrl(),
    );
    proveedores.push(proveedor);
  }

  component.servicioDetail= new ServicioDetail(
    faker.datatype.number(),
        faker.lorem.sentence(),
        faker.lorem.sentence(),
        faker.datatype.number(),
        faker.lorem.sentence(),
        faker.image.imageUrl(),
        proveedores
  );

  fixture.detectChanges();
   debug = fixture.debugElement;
});

it('should have a p.h3.p-3 element with servicioDetail.name', () => {
  const element: HTMLElement = debug.query(By.css('p.h3.p-3')).nativeElement;
  expect(element.textContent).toContain(component.servicioDetail.nombre);
});
it('should have an img element with src= serviicoDetail.image', () => {
  expect(debug.query(By.css('img')).attributes['src']).toEqual(
    component.servicioDetail.imagenURL
  );
});

it('should have an img element with alt= servicioDetail.name', () => {
  expect(debug.query(By.css('img')).attributes['alt']).toEqual(
    component.servicioDetail.nombre
  );
});

it('should have one dd tag for component.servicioDetail.tipoServicio', () => {
  const allDt : DebugElement[] = debug.queryAll(By.css('dt'));
  const node = allDt.find((value) => {
    return value.nativeElement.textContent == 'Tipo de servicio';
  });
  expect(node?.nativeElement.nextSibling.textContent).toContain(component.servicioDetail.tipoServicio);
});

it('should have one dd tag for component.servicioDetail.descripcion', () => {
  const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
  const node = allDt.find((value) => {
    return value.nativeElement.textContent == 'Descripción';
  });
  expect(node?.nativeElement.nextSibling.textContent).toContain(component.servicioDetail.descripcion);
});

it('should have one dd tag for component.servicioDetail.precio', () => {
  const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
  const node = allDt.find((value) => {
    return value.nativeElement.textContent == 'Precio';
  });
  expect(node?.nativeElement.nextSibling.textContent).toContain(component.servicioDetail.precio);
});




});
