export type AccountType = 'SAVINGS' | 'CHECKING';
export type AccountStatus = 'ACTIVE' | 'INACTIVE';

export interface Account {
  id: number;
  accountNumber: string;
  type: AccountType;
  status: AccountStatus;
  balance: number;
  clientId?: number;
}

export interface AccountPayload {
  type: AccountType;
  initialBalance?: number;
}
