import { Component, EventEmitter, Input, Output, inject } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, ValidatorFn, Validators } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { provideNativeDateAdapter } from '@angular/material/core';
import { MatIconModule } from '@angular/material/icon';

import { Client, ClientPayload, IdentificationType } from '../../models/client.model';

@Component({
  selector: 'app-client-form',
  standalone: true,
  imports: [
    NgFor,
    NgIf,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule,
    MatDatepickerModule,
    MatIconModule
  ],
  providers: [provideNativeDateAdapter()],
  templateUrl: './client-form.component.html',
  styleUrl: './client-form.component.css'
})
export class ClientFormComponent {
  private readonly fb = inject(FormBuilder);

  @Input() set client(value: Client | null) {
    if (value) {
      this.form.patchValue(value);
    } else {
      this.form.reset();
    }
  }

  @Output() readonly submitForm = new EventEmitter<ClientPayload>();
  @Output() readonly cancelForm = new EventEmitter<void>();

  readonly identificationTypes: IdentificationType[] = ['CC', 'CE', 'PASSPORT'];

  protected readonly form = this.fb.nonNullable.group({
    firstName: ['', [Validators.required, Validators.minLength(2)]],
    lastName: ['', [Validators.required, Validators.minLength(2)]],
    identificationType: ['CC' as IdentificationType, Validators.required],
    identificationNumber: ['', [Validators.required, Validators.minLength(5)]],
    email: ['', [Validators.required, Validators.email]],
    birthDate: ['', [Validators.required, this.adultValidator()]]
  });

  protected adultValidator(): ValidatorFn {
    return control => {
      const value = control.value;
      if (!value) {
        return null;
      }
      const birthDate = new Date(value);
      const now = new Date();
      const eighteenth = new Date(birthDate);
      eighteenth.setFullYear(birthDate.getFullYear() + 18);
      if (now >= eighteenth) {
        return null;
      }
      return { minAge: true };
    };
  }

  protected handleSubmit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.submitForm.emit(this.form.getRawValue() as ClientPayload);
  }

  protected handleCancel(): void {
    this.cancelForm.emit();
  }
}
