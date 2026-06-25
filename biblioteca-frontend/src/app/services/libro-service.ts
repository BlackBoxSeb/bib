import { Injectable } from '@angular/core';
import { Libro } from '../models/libro';
import { Genere } from '../models/genere';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class LibroService {

  private apiUrl = 'http://localhost:8080/api/libro';

  constructor(private http: HttpClient) {}

  getLibri(): Observable<Libro[]> {
    return this.http.get<Libro[]>(this.apiUrl);
  }

  getLibriByGenere(genere: string): Observable<Libro[]> {
    return this.http.get<Libro[]>(this.apiUrl + '/genere/' + genere);
  }

  getGeneri(): Observable<Genere[]> {
    return this.http.get<Genere[]>(this.apiUrl + '/generi');
  }

  getPrezzoMedio(): Observable<number> {
  return this.http.get<number>(this.apiUrl + '/prezzo-medio');
}

getLibroPiuCaro(): Observable<Libro> {
  return this.http.get<Libro>(this.apiUrl + '/piu-caro');
}

getLibroMenoCaro(): Observable<Libro> {
  return this.http.get<Libro>(this.apiUrl + '/meno-caro');
}
}

