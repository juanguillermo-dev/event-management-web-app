/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';

import { PaqueteListComponent } from './paquete-list.component';
import { HttpClientModule } from '@angular/common/http';
import { Evento } from 'src/app/evento/evento';
import { Paquete } from '../paquete';
import { PaqueteService } from '../paquete.service';
import { Usuario } from 'src/app/usuario/usuario';
import { Ubicacion } from 'src/app/ubicacion/ubicacion';

describe('PaqueteListComponent', () => {
  let component: PaqueteListComponent;
  let fixture: ComponentFixture<PaqueteListComponent>;
  let debug: DebugElement;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientModule],
      declarations: [ PaqueteListComponent ],
      providers: [PaqueteService]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PaqueteListComponent);
    component = fixture.componentInstance;

    const usuario = new Usuario(
      faker.lorem.sentence(),
      faker.lorem.sentence(),

    );

    const ubicacion = new Ubicacion(
      faker.datatype.number(),
      faker.datatype.number(),

    );

    const evento = new Evento(
      faker.datatype.number(),
      faker.lorem.sentence(),
      faker.lorem.sentence(),
      faker.datatype.number(),
      faker.date.past(),
      faker.datatype.number(),
      faker.image.imageUrl(),
      usuario,
      ubicacion
    );

    for(let i = 0; i < 10; i++) {
      const paquete = new Paquete(
        faker.lorem.sentence(),
        faker.image.imageUrl(),
        faker.datatype.number()
      );
      component.paquetes.push(paquete);
    }
    fixture.detectChanges();
    debug = fixture.debugElement;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should have 8 <div.col.mb-2> elements', () => {
    expect(debug.queryAll(By.css('div.col.mb-2'))).toHaveSize(10)
  });

  it('should have 8 <card.p-2> elements', () => {
    expect(debug.queryAll(By.css('div.card.p-2'))).toHaveSize(10)
  });

  it('should have 8 <img> elements', () => {
    expect(debug.queryAll(By.css('img'))).toHaveSize(10)
  });

  it('should have 8 <div.card-body> elements', () => {
    expect(debug.queryAll(By.css('div.card-body'))).toHaveSize(10)
  });

  it('should have the corresponding src to the paquete image and alt to the paquete nombre', () => {
    debug.queryAll(By.css('img')).forEach((img, i)=>{
      expect(img.attributes['src']).toEqual(
        component.paquetes[i].imagen)

      expect(img.attributes['alt']).toEqual(
        component.paquetes[i].nombre)
    })
  });

  it('should have h5 tag with the paquete.nombre', () => {
    debug.queryAll(By.css('h5.card-title')).forEach((h5, i)=>{
      expect(h5.nativeElement.textContent).toContain(component.paquetes[i].nombre)
    });
  });

  it('should have 9 <div.col.mb-2> elements and the deleted paquete should not exist', () => {
    const paquete = component.paquetes.pop()!;
    fixture.detectChanges();
    expect(debug.queryAll(By.css('div.col.mb-2'))).toHaveSize(9)

    debug.queryAll(By.css('div.col.mb-2')).forEach((selector, i)=>{
      expect(selector.nativeElement.textContent).not.toContain(paquete.nombre);
    });


  });




















});
