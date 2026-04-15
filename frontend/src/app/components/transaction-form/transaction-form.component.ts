import { Component, EventEmitter, Input, Output, inject } from '@angular/core';
import { NgIf } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatRadioModule } from '@angular/material/radio';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';

import { TransactionPayload, TransactionType } from '../../models/transaction.model';

@Component({
  selector: 'app-transaction-form',
  standalone: true,
  imports: [NgIf, ReactiveFormsModule, MatRadioModule, MatFormFieldModule, MatInputModule, MatButtonModule],
  templateUrl: './transaction-form.component.html',
  styleUrl: './transaction-form.component.css'
})
export class TransactionFormComponent {
  private readonly fb = inject(FormBuilder);

  @Input() loading = false;
  @Input() disabled = false;
  @Output() readonly submitForm = new EventEmitter<TransactionPayload>();

  protected readonly form = this.fb.nonNullable.group({
    type: ['DEPOSIT' as TransactionType, Validators.required],
    amount: [0 as number | null, [Validators.required, Validators.min(1)]]
  });

  protected handleSubmit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const payload = this.form.getRawValue();
    this.submitForm.emit({ type: payload.type, amount: payload.amount as number });
    this.form.reset({ type: 'DEPOSIT', amount: 0 });
  }
}
