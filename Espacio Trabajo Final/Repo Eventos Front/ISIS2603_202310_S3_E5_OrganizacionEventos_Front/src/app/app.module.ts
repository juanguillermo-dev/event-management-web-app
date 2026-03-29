import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';

import { ServicioModule } from './servicio/servicio.module';
import { ComentarioModule } from './comentario/comentario.module';
import { ProveedorModule } from './proveedor/proveedor.module';
import { EventoModule } from './evento/evento.module';
import { UsuarioModule } from './usuario/usuario.module';
import { UbicacionModule } from './ubicacion/ubicacion.module';
import { PaqueteModule } from './paquete/paquete.module';
import { HomeRoutingModule } from './home/home-routing.module';
import { FormsModule } from '@angular/forms';
import { FilterPipe } from './paquete/pipes/filter.pipe';


@NgModule({
  declarations: [
    AppComponent,
    FilterPipe
   ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    ComentarioModule,
    ProveedorModule,
    ServicioModule,
    EventoModule,
    UsuarioModule,
    UbicacionModule,
    PaqueteModule,
    HomeRoutingModule,
    FormsModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
