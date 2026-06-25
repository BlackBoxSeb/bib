import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';

import { Libro } from '../../models/libro';
import { Genere } from '../../models/genere';
import { LibroService } from '../../services/libro-service';

@Component({
  selector: 'app-libri',
  imports: [CommonModule],
  templateUrl: './libri.html',
  styleUrls: ['./libri.css'],
})
export class Libri implements OnInit {

  libri = signal<Libro[]>([]);
  generi = signal<Genere[]>([]);

  constructor(private libroService: LibroService) {}

  ngOnInit(): void {
    this.Libri();
    this.caricaGeneri();
    this.caricaPrezzoMedio();
this.caricaLibroPiuCaro();
this.caricaLibroMenoCaro();
  }

  private Libri(): void {
    this.libroService.getLibri().subscribe({
      next: (data) => {
        this.libri.set(data);
      },
      error: (err) => {
        console.error('Errore nel recupero dei libri', err);
      }
    });
  }

  private caricaGeneri(): void {
    this.libroService.getGeneri().subscribe({
      next: (data) => {
        this.generi.set(data);
      },
      error: (err) => {
        console.error('Errore nel recupero dei generi', err);
      }
    });
  }

  filtraPerGenere(gener: string): void {
    this.libroService.getLibriByGenere(gener).subscribe({
      next: (data) => {
        this.libri.set(data);
      },
      error: (err) => {
        console.error('Errore nel filtro per genere', err);
      }
    });
  }

  mostraTutti(): void {
    this.Libri();
  }

  prezzoMedio = signal<number>(0);

libroPiuCaro = signal<Libro | null>(null);

libroMenoCaro = signal<Libro | null>(null);

private caricaPrezzoMedio(): void {

  this.libroService.getPrezzoMedio().subscribe({

    next: (data) => {
      this.prezzoMedio.set(data);
    },

    error: (err) => {
      console.error(err);
    }

  });

}

private caricaLibroPiuCaro(): void {

  this.libroService.getLibroPiuCaro().subscribe({

    next: (data) => {
      this.libroPiuCaro.set(data);
    },

    error: (err) => {
      console.error(err);
    }

  });

}

private caricaLibroMenoCaro(): void {

  this.libroService.getLibroMenoCaro().subscribe({

    next: (data) => {
      this.libroMenoCaro.set(data);
    },

    error: (err) => {
      console.error(err);
    }

  });

}



}



