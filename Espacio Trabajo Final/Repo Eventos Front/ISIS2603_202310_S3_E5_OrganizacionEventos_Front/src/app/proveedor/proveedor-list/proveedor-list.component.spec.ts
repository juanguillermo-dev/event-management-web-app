import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';
import { faker } from '@faker-js/faker';
import {ProveedorListComponent} from './proveedor-list.component';
import { HttpClientModule } from '@angular/common/http';
import { ProveedorService } from '../proveedor.service';
import { ProveedorDetail } from '../proveedorDetail';

describe ('ProveedorListComponent', () => {
  let component: ProveedorListComponent;
  let fixture: ComponentFixture<ProveedorListComponent>;
  let debug: DebugElement;


  beforeEach (async (() => {
    TestBed.configureTestingModule ({
      imports: [HttpClientModule],
      declarations: [ ProveedorListComponent ],
      providers: [ ProveedorService ]
    })
    .compileComponents ();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ProveedorListComponent);
    component = fixture.componentInstance;

    for(let i = 0; i < 3; i++) {
      const proveedor = new ProveedorDetail(
        faker.datatype.number(),
        faker.lorem.sentence(),
        faker.lorem.sentence(),
        faker.lorem.sentence(),
        faker.image.imageUrl(),
        [],
        []
      );
      component.proveedores.push(proveedor);
    }

    fixture.detectChanges();
    debug = fixture.debugElement;
  });

  it ('should create', () => {
    expect (component).toBeTruthy ();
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

  it('should have 2 <div.card-body> elements', () => {
    expect(debug.queryAll(By.css('div.card-body'))).toHaveSize(3)
  });
  it('should have the corresponding src to the proveedor image and alt to the proveedor name', () => {
   debug.queryAll(By.css('img')).forEach((img, i)=>{
     expect(img.attributes['src']).toEqual(
       component.proveedores[i].imagenUrl)

     expect(img.attributes['alt']).toEqual(
       component.proveedores[i].nombre)
   })
 });
 it('should have h5 tag with the proveedor.name', () => {
   debug.queryAll(By.css('h5.card-title')).forEach((h5, i)=>{
     expect(h5.nativeElement.textContent).toContain(component.proveedores[i].nombre)
   });
 });
 it('should have 2 <div.col.mb-2> elements and the deleted proveedor should not exist', () => {
  const proveedor = component.proveedores.pop()!;
  fixture.detectChanges();
  expect(debug.queryAll(By.css('div.col.mb-2'))).toHaveSize(2)

  debug.queryAll(By.css('div.col.mb-2')).forEach((selector, i)=>{
    expect(selector.nativeElement.textContent).not.toContain(proveedor.nombre);
  });
});
});
