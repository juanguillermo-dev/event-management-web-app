--Proveedores y servicios
insert into  PROVEEDOR_ENTITY values (1,  'Proveedor Colombina es una empresa líder en el suministro de comida colombiana de alta calidad.', 'https://upload.wikimedia.org/wikipedia/commons/0/06/Colombina.png','Proveedores colombina','Catering');
insert into  PROVEEDOR_ENTITY values (2,  'En Frescura Natural, nuestra frutería y proveeduría, nos enorgullece llevar la frescura y vitalidad de las frutas y verduras directamente a tu mesa.', 'https://img.freepik.com/fotos-premium/coleccion-verduras-aisladas-fondo-blanco_44074-1573.jpg?w=2000','Frescura Natural','Catering');
insert into  PROVEEDOR_ENTITY values (3, 'Proveedor Fresh Green es el principal proveedor de verduras frescas, comprometido en llevar la vitalidad y el sabor de la naturaleza directamente a tu cocina.','https://www.nutricionyentrenamiento.fit/images/notas/384.jpg','Fresh Green','Catering');
insert into  SERVICIO_ENTITY values (1,'Un arte que transforma el alimento en amor y alegría, nutre el alma y el cuerpo, cautiva paladares, conquista corazones. Queremos despertar admiración en cada cliente por servir Arte-Sano con amor y alegría a precios razonables.','https://www.mambogota.com/wp-content/uploads/2018/05/logo-Crepes-Waffles-01.png','Crepes & Waffles',50000,'Catering');
insert into  SERVICIO_ENTITY values (2,'Andrés Carne de Res es un lugar recolector, reciclador, un espacio que se ha vestido con el tiempo, un ámbito que incorpora la alegría, sabores y cultura locombiana en una misma nave, en un mismo bus alucinado.','https://www.nicepng.com/png/detail/346-3467805_logo-andrs-carne-de-res-andres-dc.png','Andrés Carne de Res',80000,'lugar');
insert into  SERVICIO_ENTITY values (3,'Tu evento soñado es posible en El Tambor. Contamos con 7 sedes campestres disponibles para hacer realidad tú evento especial.','https://cdn0.matrimonio.com.co/vendor/0907/3_2/960/jpg/82417419-10162823042210015-3523174390306963456-o_10_130907-158443762786577.jpeg','El Tambor',70000,'lugar');
insert into  PROVEEDOR_ENTITY_SERVICIOS values (1,1);
insert into  PROVEEDOR_ENTITY_SERVICIOS values (2,2);
insert into  PROVEEDOR_ENTITY_SERVICIOS values (3,3);
--Comentarios
INSERT INTO COMENTARIO_ENTITY values (1, 5, 'Excelente servicio', 'John Doe', '¡Altamente recomendado!', 1);
INSERT INTO COMENTARIO_ENTITY values (2, 4, 'Buen trabajo', 'Jane Smith', 'Muy satisfecha', 1);
INSERT INTO COMENTARIO_ENTITY values (3, 3, 'Podría mejorar en algunos aspectos', 'Robert Johnson', 'Regular', 2);
INSERT INTO COMENTARIO_ENTITY values (4, 2, 'Mala experiencia, no lo recomendaría', 'Emily Davis', 'Decepcionante', 2);
INSERT INTO COMENTARIO_ENTITY values (5, 1, 'No cumplió con las expectativas', 'Michael Wilson', 'Muy insatisfecho', 3);
INSERT INTO COMENTARIO_ENTITY values (6, 5, '¡Increíble servicio! Altamente recomendado', 'Jessica Thompson', 'Experiencia fantástica', 3);



insert into PAQUETE_ENTITY values (1, 'https://eventfeststudio.com/wp-content/uploads/2023/01/EVENTOS-PETIT-1-1024x576.png', 'Petite Gold', 100);
insert into PAQUETE_ENTITY values (2, 'https://img.clasf.co/2019/10/05/SALN-DE-EVENTOS-PARA-TOCA-OCASIN-PAQUETES-COMPLETOS-AL-20191005103315.9347870015.jpg', 'Bufet y Banquete', 200);
insert into PAQUETE_ENTITY values (3, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSy43pMXW2R0WMTkvPWOM8SEEJYQh-VCgQx_jIPWkSsgtFx1WP8fZkhGUT9TPLCLxoUCs0&usqp=CAU', 'Paquete Basico', 300);
insert into PAQUETE_ENTITY values (4, 'https://i.ytimg.com/vi/EUwfMPJmMcM/maxresdefault.jpg', 'Paquete 200 Personas', 400);
insert into PAQUETE_ENTITY values (5, 'https://www.eventos299.com/wp-content/uploads/2022/04/Rosa-Boda-Fotogramas-Cuadros-Portada-de-Facebook-1024x390.png', 'Todo Incluido', 500);
insert into PAQUETE_ENTITY values (6, 'https://manoamano.s3.amazonaws.com/uploads/offer/image_1/69347/paquetes-de-foto-y-video-para-eventos-1-743a10748fea9b2c.jpg', 'Digital Foto & Video', 600);
insert into PAQUETE_ENTITY values (7, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSdHvQoPT9_TFqoS8fjGiDY5unaFecGVCScSw&usqp=CAU', 'Paquete 15 Años', 700);
insert into PAQUETE_ENTITY values (8, 'https://fotoestudiolinares.com/wp-content/uploads/2019/03/97f4541c-18d8-40f5-bc50-319fa591e5b8-640x640.jpg', 'Paquete Fotografico', 800);

insert into  PAQUETE_ENTITY_SERVICIOS values (1,1);
insert into  PAQUETE_ENTITY_SERVICIOS values (1,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (2,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (2,3);
insert into  PAQUETE_ENTITY_SERVICIOS values (3,1);
insert into  PAQUETE_ENTITY_SERVICIOS values (3,3);
insert into  PAQUETE_ENTITY_SERVICIOS values (4,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (4,1);
insert into  PAQUETE_ENTITY_SERVICIOS values (5,3);
insert into  PAQUETE_ENTITY_SERVICIOS values (5,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (6,3);
insert into  PAQUETE_ENTITY_SERVICIOS values (6,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (7,1);
insert into  PAQUETE_ENTITY_SERVICIOS values (7,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (7,3);
insert into  PAQUETE_ENTITY_SERVICIOS values (8,3);
insert into  PAQUETE_ENTITY_SERVICIOS values (8,2);
insert into  PAQUETE_ENTITY_SERVICIOS values (8,1);



--UBICACION
INSERT INTO UBICACION_ENTITY (ID, LATITUD, LONGITUD, PROVEEDOR_ID)
VALUES (1, '4.6604638', '-74.0618166', 1);

INSERT INTO UBICACION_ENTITY (ID, LATITUD, LONGITUD, PROVEEDOR_ID)
VALUES (2, '4.6601837', '-74.0514908', 1);

INSERT INTO UBICACION_ENTITY (ID, LATITUD, LONGITUD, PROVEEDOR_ID)
VALUES (3, '10.4193386', '-75.5562635', 1);

INSERT INTO UBICACION_ENTITY (ID, LATITUD, LONGITUD, PROVEEDOR_ID)
VALUES (4, '4.6689769', '-74.0538625', 1);


--USUARIO
INSERT INTO USUARIO_ENTITY (ID, CORREO, NOMBRE)
VALUES (1, 'usuario1@example.com', 'Usuario 1');

INSERT INTO USUARIO_ENTITY (ID, CORREO, NOMBRE)
VALUES (2, 'usuario2@example.com', 'Usuario 2');

INSERT INTO USUARIO_ENTITY (ID, CORREO, NOMBRE)
VALUES (3, 'usuario3@example.com', 'Usuario 3');

INSERT INTO USUARIO_ENTITY (ID, CORREO, NOMBRE)
VALUES (4, 'usuario4@example.com', 'Usuario 4');

INSERT INTO USUARIO_ENTITY (ID, CORREO, NOMBRE)
VALUES (5, 'usuario5@example.com', 'Universidad de Los Andes');


--EVENTO
INSERT INTO EVENTO_ENTITY (ID, ESTADO_DEORGANIZACION, FECHA, GASTO_APROXIMADO, IMAGENURL, NOMBRE, NUM_INVITADOS, UBICACION_ID, USUARIO_ID)
VALUES (1, 'Organizado', '2023-06-20', 1000, 'https://cevents.es/wp-content/uploads/2022/10/organizacion-eventos-online.jpg', 'Evento Artistico', 50, 1, 1);

INSERT INTO EVENTO_ENTITY (ID, ESTADO_DEORGANIZACION, FECHA, GASTO_APROXIMADO, IMAGENURL, NOMBRE, NUM_INVITADOS, UBICACION_ID, USUARIO_ID)
VALUES (2, 'En proceso', '2023-06-15', 2000, 'https://www.esneca.com/wp-content/uploads/eventos-sociales.jpg', 'Comida Formal', 100, 2, 2);

INSERT INTO EVENTO_ENTITY (ID, ESTADO_DEORGANIZACION, FECHA, GASTO_APROXIMADO, IMAGENURL, NOMBRE, NUM_INVITADOS, UBICACION_ID, USUARIO_ID)
VALUES (3, 'Organizado', '2023-07-10', 1500, 'https://www.cesuma.mx/images/easyblog_articles/183/b2ap3_amp_organizacin-de-eventos.jpg', 'Boda Calida', 75, 3, 3);

INSERT INTO EVENTO_ENTITY (ID, ESTADO_DEORGANIZACION, FECHA, GASTO_APROXIMADO, IMAGENURL, NOMBRE, NUM_INVITADOS, UBICACION_ID, USUARIO_ID)
VALUES (4, 'En proceso', '2023-08-05', 1800, 'https://billetto.es/blog/wp-content/uploads/2019/10/matty-adame-nLUb9GThIcg-unsplash-e1568377747157.jpg', 'Evento Discoteca', 90, 4, 4);

INSERT INTO EVENTO_ENTITY (ID, ESTADO_DEORGANIZACION, FECHA, GASTO_APROXIMADO, IMAGENURL, NOMBRE, NUM_INVITADOS, UBICACION_ID, USUARIO_ID)
VALUES (5, 'Finalizado', '2023-04-15', 1800, 'https://uniandes.edu.co/sites/default/files/grados-2022-1-d-izq.jpg', 'Grado Universitario', 200, 2, 5);

INSERT INTO EVENTO_ENTITY (ID, ESTADO_DEORGANIZACION, FECHA, GASTO_APROXIMADO, IMAGENURL, NOMBRE, NUM_INVITADOS, UBICACION_ID, USUARIO_ID)
VALUES (6, 'Cotización', '2023-10-05', 1800, 'https://cdn0.matrimonio.com.co/vendor/0375/3_2/960/jpeg/whatsapp-image-2019-05-22-at-9-24-15-am_10_110375-1568033980.jpeg', 'Boda en Cartagena', 250, 3, 2);

--EVENTO_SERVICIO
INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (1, 1);

INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (2, 1);
INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (2, 2);

INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (3, 1);

INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (4, 1);

INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (5, 1);

INSERT INTO EVENTO_ENTITY_SERVICIOS (EVENTOS_ID, SERVICIOS_ID)
VALUES (6, 2);
