/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';


import { EventoListComponent } from './evento-list.component';
import { EventoDetail } from '../eventoDetail';
import { Usuario } from 'src/app/usuario/usuario';
import { Ubicacion } from 'src/app/ubicacion/ubicacion';

describe('EventoListComponent', () => {
  let component: EventoListComponent;
  let fixture: ComponentFixture<EventoListComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ EventoListComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(EventoListComponent);
    component = fixture.componentInstance;

    const usuario = new Usuario(
      faker.lorem.sentence(),
      faker.lorem.sentence(),

    );

    const ubicacion = new Ubicacion(
      faker.datatype.number(),
      faker.datatype.number(),

    );

    for(let i = 0; i < 10; i++) {
      const evento = new EventoDetail(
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
      component.eventos.push(evento);
    }

    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

});


