/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';

import { ComentarioListComponent } from './comentarioList.component';
import { HttpClientModule } from '@angular/common/http';
import { ComentarioServiceService } from '../comentarioService.service';
import { Proveedor } from 'src/app/proveedor/proveedor';
import { Comentario } from '../comentario';

describe('ComentarioListComponent', () => {
  let component: ComentarioListComponent;
  let fixture: ComponentFixture<ComentarioListComponent>;
  let debug: DebugElement;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientModule],
      declarations: [ ComentarioListComponent ],
      providers: [ComentarioServiceService]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ComentarioListComponent);
    component = fixture.componentInstance;

    let proveedor = new Proveedor(faker.datatype.number(),faker.lorem.sentence(), faker.lorem.sentence(),faker.lorem.sentence(),faker.lorem.sentence());

    for(let i = 0; i < 10; i++) {
      let comentario = new Comentario(faker.datatype.number(),faker.lorem.sentence(), faker.lorem.sentence(),faker.lorem.sentence(), faker.datatype.number(),proveedor);
      component.comentarios.push(comentario);
    }
    fixture.detectChanges();
    debug = fixture.debugElement;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should have 10 <div.col.mb-2> elements', () => {
    expect(debug.queryAll(By.css('div.col.mb-2'))).toHaveSize(10)
  });

  it('should have 10 <card.p-2> elements', () => {
    expect(debug.queryAll(By.css('div.card.p-2'))).toHaveSize(10)
  });

  it('should have h5 tag with the comentario.name', () => {
    debug.queryAll(By.css('h5.card-title')).forEach((h5, i)=>{
      expect(h5.nativeElement.textContent).toContain(component.comentarios[i].titulo)
    });
  });

});
