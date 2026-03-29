/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';

import { faker } from '@faker-js/faker';
import { ServicioListComponent } from './servicio-list.component';
import { HttpClientModule } from '@angular/common/http';
import { Servicio } from '../servicio';
import { ServicioService } from '../servicio.service';
import { ServicioDetail } from '../servicioDetail';

describe('ServicioListComponent', () => {
  let component: ServicioListComponent;
  let fixture: ComponentFixture<ServicioListComponent>;
  let debug: DebugElement;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientModule],
      declarations: [ ServicioListComponent ],
      providers: [ ServicioService ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ServicioListComponent);
    component = fixture.componentInstance;



    for(let i = 0; i < 3; i++) {
      const servicio = new ServicioDetail(
        
        faker.datatype.number(),
        faker.lorem.sentence(),
        faker.lorem.sentence(),
        faker.datatype.number(),
        faker.lorem.sentence(),
        faker.image.imageUrl(),
        []
      );
      component.servicios.push(servicio);
    }
    fixture.detectChanges();
    debug = fixture.debugElement;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should have 3 <div.col.mb-2> elements', () => {
    expect(debug.queryAll(By.css('div.col.mb-2'))).toHaveSize(3)
  });

  it('should have 3 <card.p-2> elements', () => {
    expect(debug.queryAll(By.css('div.card.p-2'))).toHaveSize(3)
  });

  it('should have 3 <img> elements', () => {
    expect(debug.queryAll(By.css('img'))).toHaveSize(3)
  });

  it('should have 3 <div.card-body> elements', () => {
    expect(debug.queryAll(By.css('div.card-body'))).toHaveSize(3)
  });
  it('should have the corresponding src to the servicio image and alt to the servicio name', () => {
   debug.queryAll(By.css('img')).forEach((img, i)=>{
     expect(img.attributes['src']).toEqual(
       component.servicios[i].imagenURL)

     expect(img.attributes['alt']).toEqual(
       component.servicios[i].nombre)
   })
 });

 it('should have h5 tag with the book.name', () => {
   debug.queryAll(By.css('h5.card-title')).forEach((h5, i)=>{
     expect(h5.nativeElement.textContent).toContain(component.servicios[i].nombre)
   });
 });

 
 it('should have 2 <div.col.mb-2> elements and the deleted book should not exist', () => {
  const servicio = component.servicios.pop()!;
  fixture.detectChanges();
  expect(debug.queryAll(By.css('div.col.mb-2'))).toHaveSize(2)

  debug.queryAll(By.css('div.col.mb-2')).forEach((selector, i)=>{
    expect(selector.nativeElement.textContent).not.toContain(servicio.nombre);
  });
});

});
