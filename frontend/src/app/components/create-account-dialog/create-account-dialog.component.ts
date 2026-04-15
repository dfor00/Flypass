import { Component, inject } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatRadioModule } from '@angular/material/radio';
import { MatIconModule } from '@angular/material/icon';

import { AccountPayload, AccountType } from '../../models/account.model';

@Component({
  selector: 'app-create-account-dialog',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    MatDialogModule,
    MatButtonModule,
    MatRadioModule,
    MatIconModule
  ],
  templateUrl: './create-account-dialog.component.html',
  styleUrl: './create-account-dialog.component.css'
})
export class CreateAccountDialogComponent {
  private readonly fb = inject(FormBuilder);
  private readonly dialogRef = inject(MatDialogRef<CreateAccountDialogComponent>);

  protected readonly form = this.fb.nonNullable.group({
    type: ['SAVINGS' as AccountType, Validators.required]
  });

  protected readonly accountTypes: { value: AccountType; label: string; prefix: string; description: string }[] = [
    { value: 'SAVINGS',  label: 'Ahorro',    prefix: '53XXXXXXXX', description: 'Cuenta de ahorros' },
    { value: 'CHECKING', label: 'Corriente', prefix: '33XXXXXXXX', description: 'Cuenta corriente' }
  ];

  protected confirm(): void {
    if (this.form.invalid) return;
    const payload: AccountPayload = { type: this.form.getRawValue().type };
    this.dialogRef.close(payload);
  }

  protected cancel(): void {
    this.dialogRef.close(null);
  }
}
