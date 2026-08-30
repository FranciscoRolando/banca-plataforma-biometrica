import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, ValidationResponse } from '../services/api.service';

@Component({
  selector: 'app-biometric-validation',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './biometric-validation.component.html'
})
export class BiometricValidationComponent {

  sampleId = '';
  documentType = 'INE';
  imageBase64 = '';
  resultado: ValidationResponse | null = null;
  errorMessage = '';
  loading = false;

  constructor(private api: ApiService) {}

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];
    if (!file) {
      return;
    }
    const reader = new FileReader();
    reader.onload = () => {
      // se quita el prefijo "data:...;base64," que agrega FileReader
      const data = String(reader.result);
      this.imageBase64 = data.split(',')[1] ?? '';
    };
    reader.readAsDataURL(file);
  }

  onSubmit(): void {
    this.errorMessage = '';
    if (!this.sampleId || !this.imageBase64) {
      this.errorMessage = 'Captura el identificador de muestra y una imagen.';
      return;
    }

    this.loading = true;
    this.api.validarMuestra(this.sampleId, this.imageBase64, this.documentType).subscribe({
      next: (res) => {
        this.loading = false;
        this.resultado = res;
      },
      error: () => {
        this.loading = false;
        this.errorMessage = 'No se pudo validar la muestra. Revisa tu sesión o inténtalo de nuevo.';
      }
    });
  }
}