/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';

import { ComentarioDetailComponent } from './comentarioDetail.component';
import { Comentario } from '../comentario';
import { Proveedor } from 'src/app/proveedor/proveedor';
import { ComentarioServiceService } from '../comentarioService.service';
import { HttpClientModule } from '@angular/common/http';

describe('ComentarioDetailComponent', () => {
  let component: ComentarioDetailComponent;
  let fixture: ComponentFixture<ComentarioDetailComponent>;
  let debug: DebugElement;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientModule],
      declarations: [ ComentarioDetailComponent ],
      providers: [ComentarioServiceService]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ComentarioDetailComponent);
    component = fixture.componentInstance;

    let proveedor = new Proveedor(faker.datatype.number(),faker.lorem.sentence(), faker.lorem.sentence(),faker.lorem.sentence(),faker.lorem.sentence());

    component.comentarioDetail = new Comentario(faker.datatype.number(),faker.lorem.sentence(), faker.lorem.sentence(),faker.lorem.sentence(), faker.datatype.number(),proveedor);

    fixture.detectChanges();
    debug = fixture.debugElement;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should have a p.h3.p-3 element with ComentarioDetail.titulo', () => {
    const element: HTMLElement = debug.query(By.css('p.h3.p-3')).nativeElement;
    expect(element.textContent).toContain(component.comentarioDetail.titulo);
  });

  it('should have one dd tag for component.comentarioDetial.Proveedor', () => {
    const allDt : DebugElement[] = debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Proveedor';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.comentarioDetail.proveedor.nombre);
  });

  it('should have one dd tag for component.comentarioDetail.nombreUsuario', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Nombre Usuario';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.comentarioDetail.nombreUsuario);
  });

  it('should have one dd tag for component.comentarioDetail.calificacion', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Calificacion';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.comentarioDetail.calificacion);
  });

  it('should have one dd tag for component.comentarioDetail.descripcion', () => {
    const allDt : DebugElement[]= debug.queryAll(By.css('dt'));
    const node = allDt.find((value) => {
      return value.nativeElement.textContent == 'Descripcion';
    });
    expect(node?.nativeElement.nextSibling.textContent).toContain(component.comentarioDetail.descripcion);
  });
});
