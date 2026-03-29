/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';

import { EventoDetailComponent } from './evento-detail.component';
import { EventoListComponent } from '../evento-list/evento-list.component';
import { EventoDetail } from '../eventoDetail';
import { Usuario } from 'src/app/usuario/usuario';
import { Ubicacion } from 'src/app/ubicacion/ubicacion';
import { Servicio } from 'src/app/servicio/servicio';

describe('EventoDetailComponent', () => {
  let component: EventoDetailComponent;
  let fixture: ComponentFixture<EventoDetailComponent>;
  let debug: DebugElement;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ EventoDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(EventoDetailComponent);
    component = fixture.componentInstance;

    const usuario = new Usuario(
      faker.lorem.sentence(),
      faker.lorem.sentence(),

    );

    const ubicacion = new Ubicacion(
      faker.datatype.number(),
      faker.datatype.number(),

    );

    const servicios: Servicio[] = [];
   for (let i = 0; i < 3; i++) {
    const servicio = new Servicio (
      faker.datatype.number(),
      faker.lorem.sentence(),
      faker.lorem.sentence(),
      faker.datatype.number(),
      faker.lorem.sentence(),
      faker.image.imageUrl(),
    );
    servicios.push(servicio);
  }

    component.eventoDetail= new EventoDetail(
      faker.datatype.number(),
      faker.lorem.sentence(),
      faker.lorem.sentence(),
      faker.datatype.number(),
      faker.date.past(),
      faker.datatype.number(),
      faker.image.imageUrl(),
      usuario,
      ubicacion,
      [],
      []
    );

    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });




  it('should have a p.h3.p-3 element with bookDetail.nombre', () => {
    const element: HTMLElement = debug.query(By.css('p.h3.p-3')).nativeElement;
    expect(element.textContent).toContain(component.eventoDetail.nombre);
  });




  it('should have an img element with src= bookDetail.imagenUrl', () => {
    expect(debug.query(By.css('img')).attributes['src']).toEqual(
      component.eventoDetail.imagenURL
    );
  });

  it('should have an img element with alt= bookDetail.nombre', () => {
    expect(debug.query(By.css('img')).attributes['alt']).toEqual(
      component.eventoDetail.nombre
    );
  });




  it('should have one dd tag for component.bookDetail.estadoDeorganizacion', () => {
    const allDt : DebugElement[] = debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Estado';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.eventoDetail.estadoDeorganizacion);
  });

  it('should have one dd tag for component.bookDetail.gastoAproximado', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Gasto';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.eventoDetail.gastoAproximado);
  });

  it('should have one dd tag for component.bookDetail.editorial.fecha', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Fecha del Evento';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.eventoDetail.fecha);
  });

  it('should have one dd tag for component.bookDetail.editorial.numInvitados', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Numero de Invitados';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.eventoDetail.numInvitados);
  });

  it('should have one dd tag for component.bookDetail.editorial.numInvitados', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Ubicacion';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.eventoDetail.ubicacion.latitud);
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.eventoDetail.ubicacion.longitud);
  });



});
