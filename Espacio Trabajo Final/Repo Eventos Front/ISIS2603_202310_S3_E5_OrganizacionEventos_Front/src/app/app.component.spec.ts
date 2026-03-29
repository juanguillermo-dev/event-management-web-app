import { HttpClientModule } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { RouterTestingModule } from '@angular/router/testing';
import { AppComponent } from './app.component';
import { ServicioListComponent } from './servicio/servicio-list/servicio-list.component';
import { ComentarioListComponent } from './comentario/comentarioList/comentarioList.component';
import { ProveedorListComponent } from './proveedor/proveedor-list/proveedor-list.component';

describe ('AppComponent', () => {
  beforeEach (async () => {
    await TestBed.configureTestingModule ({
      imports: [ RouterTestingModule,HttpClientModule ],
      declarations: [ AppComponent,ServicioListComponent,ComentarioListComponent,ProveedorListComponent ]
    }).compileComponents ();
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(AppComponent);
    const app = fixture.componentInstance;
    expect(app).toBeTruthy();
  });

  it(`should have as title 'base-project'`, () => {
    const fixture = TestBed.createComponent(AppComponent);
    const app = fixture.componentInstance;
    expect(app.title).toEqual('base-project');
  });

});
