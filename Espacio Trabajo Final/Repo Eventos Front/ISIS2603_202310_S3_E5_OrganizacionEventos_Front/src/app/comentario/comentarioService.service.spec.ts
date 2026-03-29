/* tslint:disable:no-unused-variable */

import { TestBed, async, inject } from '@angular/core/testing';
import { ComentarioServiceService } from './comentarioService.service';
import { HttpClientTestingModule } from '@angular/common/http/testing';

describe('Service: ComentarioService', () => {
  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [ComentarioServiceService],
      imports: [HttpClientTestingModule]
    });
  });

  it('should ...', inject([ComentarioServiceService], (service: ComentarioServiceService) => {
    expect(service).toBeTruthy();
  }));
});
